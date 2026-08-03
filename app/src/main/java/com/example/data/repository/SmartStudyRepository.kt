package com.example.data.repository

import com.example.data.model.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

object SmartStudyRepository {

    val academicLevels = listOf(
        // PRIMAIRE
        AcademicLevel("cp1", "CP1", "Primaire", null, "Cours Préparatoire 1ère année", 4),
        AcademicLevel("cp2", "CP2", "Primaire", null, "Cours Préparatoire 2ème année", 4),
        AcademicLevel("ce1", "CE1", "Primaire", null, "Cours Élémentaire 1ère année", 5),
        AcademicLevel("ce2", "CE2", "Primaire", null, "Cours Élémentaire 2ème année", 5),
        AcademicLevel("cm1", "CM1", "Primaire", null, "Cours Moyen 1ère année", 6),
        AcademicLevel("cm2", "CM2", "Primaire", "CEPE", "Examen du Certificat d'Études Primaires Élémentaires", 6),

        // COLLÈGE
        AcademicLevel("6e", "6ème", "Collège", null, "Classe de Sixième", 8),
        AcademicLevel("5e", "5ème", "Collège", null, "Classe de Cinquième", 8),
        AcademicLevel("4e", "4ème", "Collège", null, "Classe de Quatrième", 9),
        AcademicLevel("3e", "3ème", "Collège", "BEPC", "Examen du Brevet d'Études du Premier Cycle", 10),

        // LYCÉE
        AcademicLevel("2nde", "Seconde C / A", "Lycée", null, "Seconde Générale & Scientifique", 10),
        AcademicLevel("1ere", "Première A / C / D", "Lycée", null, "Première - Préparation Épreuves Anticipées", 11),
        AcademicLevel("tle_a", "Terminale A", "Lycée", "BAC A", "Série Littéraire (Philosophie, Français, Langues)", 11),
        AcademicLevel("tle_c", "Terminale C", "Lycée", "BAC C", "Série Scientifique Mathematiques & Physique", 11),
        AcademicLevel("tle_d", "Terminale D", "Lycée", "BAC D", "Série Scientifique SVT, Physique & Mathématiques", 11),
        AcademicLevel("tle_g1", "Terminale G1", "Lycée", "BAC G1", "Secrétariat & Techniques Administratives", 10),
        AcademicLevel("tle_g2", "Terminale G2", "Lycée", "BAC G2", "Comptabilité & Gestion Financière", 10),
        AcademicLevel("tle_f", "Terminale F", "Lycée", "BAC F", "Série Technique & Génie Électrique/Mécanique", 10),

        // UNIVERSITÉ & CONCOURS
        AcademicLevel("univ", "Université & BTS", "Supérieur & Concours", "BTS", "LMD, BTS, Grandes Écoles", 12),
        AcademicLevel("concours", "Prépa Concours CI", "Supérieur & Concours", "Concours", "CAFOP, INFAS, ENA, Police, Gendarmerie", 8)
    )

    val subjects = listOf(
        SubjectItem("math", "Mathématiques", "📐", 5, "Algèbre, Géométrie, Analyse & Probabilités", 18, "#FF7A00"),
        SubjectItem("pc", "Physique-Chimie", "🧪", 4, "Mécanique, Électricité, Chimie Organique", 15, "#009A44"),
        SubjectItem("svt", "SVT", "🧬", 4, "Génétique, Immunologie, Écologie & Géologie", 14, "#00B050"),
        SubjectItem("philo", "Philosophie", "📜", 5, "L'Homme, La Société, Connaissance & Action", 12, "#9B59B6"),
        SubjectItem("fr", "Français", "📚", 4, "Dissertation Littéraire, Commentaire Composé", 16, "#E67E22"),
        SubjectItem("ang", "Anglais", "🇬🇧", 3, "Grammar, Reading Comprehension & Essays", 12, "#2980B9"),
        SubjectItem("hg", "Histoire-Géographie", "🌍", 4, "Histoire de la Côte d'Ivoire & Géographie Économique", 15, "#D35400"),
        SubjectItem("edhc", "EDHC", "⚖️", 2, "Droits de l'Homme, Citoyenneté & Intérêt Général", 8, "#16A085"),
        SubjectItem("info", "Informatique / TIC", "💻", 2, "Algorithmique, Bureautique & Culture Numérique", 10, "#34495E"),
        SubjectItem("compta", "Comptabilité & Gestion", "📊", 4, "Bilan, Compte de Résultat, Opérations Courantes", 12, "#27AE60")
    )

    val pastExamPapers = listOf(
        ExamPaper(
            id = "bac_d_math_2024",
            title = "BAC D 2024 - Mathématiques",
            examType = "BAC D",
            year = 2024,
            subject = "Mathématiques",
            durationMinutes = 240,
            coefficient = 4,
            difficulty = "Difficile",
            questions = listOf(
                "Exercice 1 (4 pts) : Résoudre dans ℝ l'équation différentielle y' - 2y = e^(2x).",
                "Exercice 2 (5 pts) : Étude de la fonction f(x) = (2x - 1)e^(-x) + 1. Calculer la limite en +∞.",
                "Problème (11 pts) : Suites numériques et intégration par parties pour calculer l'aire sous la courbe C_f."
            ),
            correctionSteps = listOf(
                "Étape 1 : Pour y' - 2y = e^(2x), la solution générale de l'équation homogène est y_h = C * e^(2x).",
                "Étape 2 : Une solution particulière est de la forme y_p = x * e^(2x). Donc f(x) = (x + C)e^(2x).",
                "Étape 3 : Calcul de limite : lim_{x→+∞} (2x-1)e^(-x) = 0 par croissance comparée. Donc lim f(x) = 1."
            ),
            methodologyTips = "Rédigez toujours les justifications de limites en citant les théorèmes du programme officiel CI."
        ),
        ExamPaper(
            id = "bac_d_svt_2024",
            title = "BAC D 2024 - SVT",
            examType = "BAC D",
            year = 2024,
            subject = "SVT",
            durationMinutes = 240,
            coefficient = 4,
            difficulty = "Moyen",
            questions = listOf(
                "Partie 1 (8 pts) : Expliquer le mécanisme de la transmission synaptique neuro-musculaire.",
                "Partie 2 (12 pts) : Exploitation de documents sur l'immunité spécifique à médiation cellulaire (LT8 / LTc)."
            ),
            correctionSteps = listOf(
                "Étape 1 : Dépolarisation du bouton synaptique → entrée des ions Ca2+.",
                "Étape 2 : Exocytose de l'acétylcoline dans la fente synaptique et fixation sur récepteurs nicotiniques.",
                "Étape 3 : Naissance du potentiel d'action musculaire (PPSE sur le sarcolemme)."
            ),
            methodologyTips = "Schématisez clairement la synapse avec des légendes complètes pour obtenir le maximum de points."
        ),
        ExamPaper(
            id = "bepc_math_2024",
            title = "BEPC 2024 - Mathématiques",
            examType = "BEPC",
            year = 2024,
            subject = "Mathématiques",
            durationMinutes = 120,
            coefficient = 3,
            difficulty = "Moyen",
            questions = listOf(
                "Exercice 1 (4 pts) : Démontrer que le triangle ABC est rectangle en A en utilisant la réciproque de Pythagore.",
                "Exercice 2 (6 pts) : Factoriser l'expression A(x) = (3x + 2)^2 - (x - 5)^2.",
                "Situation d'évaluation (10 pts) : Calcul d'aire d'un champ de cacao à Yamoussoukro."
            ),
            correctionSteps = listOf(
                "Étape 1 : BC² = 10² = 100. AB² + AC² = 6² + 8² = 36 + 64 = 100. Comme BC² = AB² + AC², ABC est rectangle.",
                "Étape 2 : A(x) est de la forme a² - b². A(x) = [(3x+2) - (x-5)] [(3x+2) + (x-5)] = (2x + 7)(4x - 3)."
            ),
            methodologyTips = "Sur la situation d'évaluation, organisez votre réponse avec : Renseignements, Démarche, Calculs, Conclusion."
        ),
        ExamPaper(
            id = "cepe_fr_2024",
            title = "CEPE 2024 - Exploitation de Texte",
            examType = "CEPE",
            year = 2024,
            subject = "Français",
            durationMinutes = 60,
            coefficient = 1,
            difficulty = "Facile",
            questions = listOf(
                "Questions de compréhension sur un texte vantant l'agriculture de la Côte d'Ivoire.",
                "Grammaire : Trouver le sujet et le COD dans la phrase : 'Kofi récolte les cabosses de cacao.'",
                "Orthographe : Accorder les adjectifs qualificatifs."
            ),
            correctionSteps = listOf(
                "1. Kofi est le sujet. 'les cabosses de cacao' est le C.O.D.",
                "2. Les paysans travaillent courageusement (accord au pluriel)."
            ),
            methodologyTips = "Lisez le texte deux fois attentivement avant de répondre aux questions."
        )
    )

    val sampleCourses = listOf(
        CourseModule(
            id = "mod_1",
            title = "Fonctions Logarithmes & Exponentielles",
            subject = "Mathématiques",
            level = "Terminale D",
            summary = "La fonction logarithme népérien ln(x) est la primitive de 1/x sur ]0, +∞[. Sa réciproque est exp(x). Propriétés fondamentales : ln(a*b) = ln(a) + ln(b).",
            keyConcepts = listOf(
                "Domaine de définition : ln(u(x)) existe ssi u(x) > 0.",
                "Limites usuelles : lim_{x→+∞} ln(x)/x = 0 ; lim_{x→0+} x*ln(x) = 0.",
                "Équation : ln(x) = a ⇔ x = e^a."
            ),
            flashcards = listOf(
                FlashcardItem("f1", "Quelle est la dérivée de ln(u(x)) ?", "u'(x) / u(x)", "Maths"),
                FlashcardItem("f2", "Que vaut ln(1) et ln(e) ?", "ln(1) = 0 et ln(e) = 1", "Maths"),
                FlashcardItem("f3", "Quelle est la limite de e^x / x en +∞ ?", "+∞ (Croissance comparée)", "Maths")
            ),
            quizQuestions = listOf(
                QuizQuestionItem("q1", "Que vaut ln(e^3) ?", listOf("1", "3", "e", "0"), 1, "Par propriété réciproque : ln(e^x) = x."),
                QuizQuestionItem("q2", "Quel est le domaine de définition de f(x) = ln(2x - 4) ?", listOf("]0, +∞[", "]2, +∞[", "[2, +∞[", "ℝ"), 1, "Il faut 2x - 4 > 0 ⇔ 2x > 4 ⇔ x > 2.")
            )
        ),
        CourseModule(
            id = "mod_2",
            title = "L'Histoire des Royaumes de Côte d'Ivoire",
            subject = "Histoire-Géographie",
            level = "3ème / BAC A",
            summary = "Étude de la formation du Royaume Sanwi, du Royaume Baoulé guidé par la Reine Pokou, et de l'Empire de Kong fondé par Sékou Ouattara.",
            keyConcepts = listOf(
                "La reine Pokou et le sacrifice au fleuve Comoé (XVIIIe siècle).",
                "L'empire commerçant de Kong sur la route de la noix de kola.",
                "La résistance de Samory Touré à l'expansion coloniale française."
            ),
            flashcards = listOf(
                FlashcardItem("f4", "Qui a fondé le royaume Baoulé ?", "La Reine Abla Pokou au XVIIIe siècle.", "Histoire"),
                FlashcardItem("f5", "Quelle ville était la capitale de l'Empire de Kong ?", "Kong, carrefour commercial du Nord.", "Histoire")
            ),
            quizQuestions = listOf(
                QuizQuestionItem("q3", "Quel fleuve la Reine Pokou a-t-elle traversé selon la tradition ?", listOf("Le Bandama", "La Comoé", "Le Sassandra", "Le Cavally"), 1, "La légende dit que la Reine Pokou a sacrifié son fils pour traverser la Comoé.")
            )
        )
    )

    val sampleHomeworkScans = listOf(
        HomeworkScanResult(
            id = "scan_1",
            subject = "Mathématiques",
            grade = 16,
            maxGrade = 20,
            title = "Devoir de Math - Limites & Étude de Fonctions",
            originalText = "Étudier la fonction f(x) = (x^2 + 1)/(x - 1). Déterminer l'asymptote oblique.",
            errorAnalysis = listOf(
                "Erreur de signe sur le calcul du reste de la division polynomiale (ligne 4).",
                "Pensez à vérifier le domaine de définition avant de calculer la limite en 1."
            ),
            stepByStepCorrection = listOf(
                "1. Domaine Df = ℝ \\ {1}.",
                "2. f(x) = x + 1 + 2/(x - 1).",
                "3. Comme lim_{x→±∞} 2/(x-1) = 0, la droite y = x + 1 est asymptote oblique en ±∞."
            ),
            reinforcementExercise = "Sujet similaire : Déterminer l'asymptote oblique de g(x) = (2x^2 - 3x + 5)/(x + 2)."
        )
    )

    val samplePlannerEvents = listOf(
        StudyPlannerEvent("p1", "Mathématiques", "Révision Nombres Complexes & BAC 2023", "Aujourd'hui", "16:00 - 17:30", 90, true),
        StudyPlannerEvent("p2", "Physique-Chimie", "Exercices Électricité & Circuit RLC", "Aujourd'hui", "18:00 - 19:15", 75, false),
        StudyPlannerEvent("p3", "Philosophie", "Fiche de Révision : La Société et l'État", "Demain", "15:00 - 16:30", 90, false),
        StudyPlannerEvent("p4", "SVT", "Quiz Immunité Cellulaire LT8", "Vendredi", "17:00 - 18:00", 60, false)
    )

    val sampleLeaderboard = listOf(
        LeaderboardStudent(1, "Kouassi Jean-Marc", "Lycée Scientifique de Yamoussoukro", "Terminale C", 3420),
        LeaderboardStudent(2, "Bamba Fatoumata", "Lycée Sainte-Marie d'Couto", "Terminale D", 3150),
        LeaderboardStudent(3, "Talibe Diallo", "Lycée Classique d'Abidjan", "Terminale D", 2850, true),
        LeaderboardStudent(4, "Yao Christian", "Collège Moderne du Plateau", "3ème", 2600),
        LeaderboardStudent(5, "Koné Mariam", "Lycée Mamie Faitai de Bingerville", "Terminale A", 2410)
    )

    val sampleBadges = listOf(
        StudyBadgeItem("b1", "Crack du BAC", "Réussi 10 annales officielles BAC/BEPC", "🎓", true),
        StudyBadgeItem("b2", "Major en Math", "Obtenu 100% de bonnes réponses à 5 quiz de Math", "📐", true),
        StudyBadgeItem("b3", "Assidu 7 Jours", "Révise chaque jour pendant une semaine", "🔥", true),
        StudyBadgeItem("b4", "Scanneur Pro", "Scan de 5 devoirs pour correction IA", "📸", true),
        StudyBadgeItem("b5", "Champion de la Classe", "Classé dans le Top 3 du classement national", "👑", false)
    )

    val subscriptionPlans = listOf(
        SubscriptionPlan(
            id = "free",
            title = "Gratuit",
            priceFcfa = "0 FCFA",
            duration = "A vie",
            description = "Accès aux cours de base et 3 consultations IA par jour.",
            features = listOf("Accès aux résumés de cours", "3 questions IA par jour", "Accès à 5 annales d'examens", "Quiz de niveau Facile")
        ),
        SubscriptionPlan(
            id = "pass_examen",
            title = "Pass Examen CI",
            priceFcfa = "1 500 FCFA",
            duration = "1 Mois (Spécial Révision)",
            description = "Idéal pour réviser avant le CEPE, BEPC ou BAC.",
            features = listOf("IA Assistant illimité", "Correction de devoirs illimitée par photo", "Annales corrigées 2018-2025", "Simulations chrono BAC/BEPC", "Support WhatsApp Tuteur"),
            isPopular = true
        ),
        SubscriptionPlan(
            id = "pass_annuel",
            title = "Pass Année Scolaire",
            priceFcfa = "10 000 FCFA",
            duration = "9 Mois (Toute l'année)",
            description = "Pour un suivi complet et la réussite garantie.",
            features = listOf("Tout du Pass Examen", "Accès Espace Parent & Enseignant", "Téléchargement fiches PDF offline", "Accès prioritaire IA Gemini 3.5 Flash")
        )
    )
}
