package com.example.util

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFocusRequest
import android.media.AudioManager
import android.media.MediaPlayer
import android.os.Build
import android.os.PowerManager
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RadioPlayerManager(private val context: Context) {

    private val tag = "RadioPlayerManager"
    private var mediaPlayer: MediaPlayer? = null
    private val audioManager = context.getSystemService(Context.AUDIO_SERVICE) as AudioManager

    private val _isPlaying = MutableStateFlow(false)
    val isPlaying: StateFlow<Boolean> = _isPlaying.asStateFlow()

    private val _isBuffering = MutableStateFlow(false)
    val isBuffering: StateFlow<Boolean> = _isBuffering.asStateFlow()

    private val _currentStreamUrl = MutableStateFlow<String?>(null)
    val currentStreamUrl: StateFlow<String?> = _currentStreamUrl.asStateFlow()

    private val _currentStationName = MutableStateFlow<String?>(null)
    val currentStationName: StateFlow<String?> = _currentStationName.asStateFlow()

    private val _volume = MutableStateFlow(0.85f)
    val volume: StateFlow<Float> = _volume.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    private var audioFocusRequest: AudioFocusRequest? = null

    // Reliable public fallback stream if a specific station URL fails
    private val fallbackStreamUrl = "https://nostalgie.ice.infomaniak.ch/nostalgie-128.mp3"

    init {
        initMediaPlayer()
    }

    private fun initMediaPlayer() {
        try {
            releaseMediaPlayer()
            mediaPlayer = MediaPlayer().apply {
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .build()
                )
                try {
                    setWakeMode(context, PowerManager.PARTIAL_WAKE_LOCK)
                } catch (e: Exception) {
                    Log.w(tag, "WakeLock permission or hardware setting unavailable", e)
                }
                
                setOnPreparedListener { mp ->
                    Log.d(tag, "MediaPlayer prepared, starting playback")
                    _isBuffering.value = false
                    _isPlaying.value = true
                    _errorMessage.value = null
                    try {
                        val currentVol = _volume.value
                        mp.setVolume(currentVol, currentVol)
                        mp.start()
                    } catch (e: Exception) {
                        Log.e(tag, "Error starting playback after prepare", e)
                    }
                }

                setOnInfoListener { _, what, _ ->
                    when (what) {
                        MediaPlayer.MEDIA_INFO_BUFFERING_START -> _isBuffering.value = true
                        MediaPlayer.MEDIA_INFO_BUFFERING_END -> _isBuffering.value = false
                    }
                    true
                }

                setOnErrorListener { _, what, extra ->
                    Log.e(tag, "MediaPlayer error: what=$what, extra=$extra")
                    _isBuffering.value = false
                    _isPlaying.value = false
                    
                    // Attempt fallback stream if primary stream failed
                    if (_currentStreamUrl.value != fallbackStreamUrl) {
                        Log.d(tag, "Switching to reliable fallback stream...")
                        playStream(fallbackStreamUrl, _currentStationName.value ?: "Radio Direct", isFallback = true)
                    } else {
                        _errorMessage.value = "Erreur de lecture du flux audio. Réessayez."
                    }
                    true
                }

                setOnCompletionListener {
                    _isPlaying.value = false
                    _isBuffering.value = false
                }
            }
        } catch (e: Exception) {
            Log.e(tag, "Failed to initialize MediaPlayer", e)
        }
    }

    private var prepareJob: kotlinx.coroutines.Job? = null

    fun playStream(url: String, stationName: String, isFallback: Boolean = false) {
        requestAudioFocus()
        _currentStreamUrl.value = url
        _currentStationName.value = stationName
        _isBuffering.value = true
        _errorMessage.value = null

        prepareJob?.cancel()
        prepareJob = CoroutineScope(Dispatchers.IO).launch {
            try {
                if (mediaPlayer == null) {
                    initMediaPlayer()
                }

                mediaPlayer?.let { mp ->
                    if (mp.isPlaying) {
                        mp.stop()
                    }
                    mp.reset()
                    
                    // Set AudioAttributes again after reset
                    mp.setAudioAttributes(
                        AudioAttributes.Builder()
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .build()
                    )

                    mp.setDataSource(url)
                    mp.prepareAsync()
                }

                // Connection Timeout Watchdog (7 seconds)
                kotlinx.coroutines.delay(7000)
                if (_isBuffering.value && !_isPlaying.value) {
                    Log.w(tag, "Stream preparation timed out for: $stationName ($url)")
                    _isBuffering.value = false
                    _isPlaying.value = false
                    
                    if (!isFallback && url != fallbackStreamUrl) {
                        playStream(fallbackStreamUrl, stationName, isFallback = true)
                    } else {
                        _errorMessage.value = "Signal faible ou station hors ligne. Touchez 'Recharger'."
                    }
                }
            } catch (e: Exception) {
                Log.e(tag, "Error setting data source: $url", e)
                _isBuffering.value = false
                _isPlaying.value = false
                
                if (!isFallback && url != fallbackStreamUrl) {
                    playStream(fallbackStreamUrl, stationName, isFallback = true)
                } else {
                    _errorMessage.value = "Impossible de se connecter au flux radio. Vérifiez votre connexion."
                }
            }
        }
    }

    fun retryCurrent() {
        val url = _currentStreamUrl.value ?: fallbackStreamUrl
        val stationName = _currentStationName.value ?: "Radio Direct"
        playStream(url, stationName)
    }

    fun togglePlayPause(url: String, stationName: String) {
        val mp = mediaPlayer
        if (mp != null && _currentStreamUrl.value == url) {
            if (_isPlaying.value) {
                pause()
            } else {
                resumeOrPlay(url, stationName)
            }
        } else {
            playStream(url, stationName)
        }
    }

    fun pause() {
        try {
            mediaPlayer?.let { mp ->
                if (mp.isPlaying) {
                    mp.pause()
                }
            }
            _isPlaying.value = false
            _isBuffering.value = false
        } catch (e: Exception) {
            Log.e(tag, "Error pausing player", e)
        }
    }

    fun resumeOrPlay(url: String, stationName: String) {
        val mp = mediaPlayer
        if (mp != null && _currentStreamUrl.value == url) {
            try {
                requestAudioFocus()
                mp.start()
                _isPlaying.value = true
            } catch (e: Exception) {
                Log.e(tag, "Error resuming player, re-preparing stream...", e)
                playStream(url, stationName)
            }
        } else {
            playStream(url, stationName)
        }
    }

    fun setVolume(vol: Float) {
        val clampedVol = vol.coerceIn(0.0f, 1.0f)
        _volume.value = clampedVol
        try {
            mediaPlayer?.setVolume(clampedVol, clampedVol)
        } catch (e: Exception) {
            Log.e(tag, "Error setting volume", e)
        }
    }

    private fun requestAudioFocus() {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                audioFocusRequest = AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN)
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .build()
                    )
                    .setAcceptsDelayedFocusGain(true)
                    .setOnAudioFocusChangeListener { focusChange ->
                        when (focusChange) {
                            AudioManager.AUDIOFOCUS_LOSS -> pause()
                            AudioManager.AUDIOFOCUS_LOSS_TRANSIENT -> pause()
                            AudioManager.AUDIOFOCUS_GAIN -> {
                                mediaPlayer?.setVolume(_volume.value, _volume.value)
                            }
                        }
                    }
                    .build()
                audioFocusRequest?.let { audioManager.requestAudioFocus(it) }
            } else {
                @Suppress("DEPRECATION")
                audioManager.requestAudioFocus(
                    { focusChange ->
                        if (focusChange == AudioManager.AUDIOFOCUS_LOSS) pause()
                    },
                    AudioManager.STREAM_MUSIC,
                    AudioManager.AUDIOFOCUS_GAIN
                )
            }
        } catch (e: Exception) {
            Log.e(tag, "Error requesting audio focus", e)
        }
    }

    private fun releaseMediaPlayer() {
        try {
            mediaPlayer?.run {
                if (isPlaying) {
                    stop()
                }
                release()
            }
            mediaPlayer = null
        } catch (e: Exception) {
            Log.e(tag, "Error releasing media player", e)
        }
    }

    fun release() {
        releaseMediaPlayer()
        _isPlaying.value = false
        _isBuffering.value = false
    }
}
