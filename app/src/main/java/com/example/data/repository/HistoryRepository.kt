package com.example.data.repository

import com.example.data.model.HistoryArticle

class HistoryRepository {

    fun getHistoryCategories(): List<Pair<String, String>> {
        return listOf(
            "royaumes" to "Royaumes ivoiriens",
            "peuples" to "Peuples & Origines",
            "traditions" to "Traditions",
            "coutumes" to "Coutumes",
            "langues" to "Langues locales",
            "personnages" to "Personnages historiques",
            "evenements" to "Grands événements",
            "monuments" to "Monuments historiques",
            "sites_classes" to "Sites classés UNESCO",
            "fetes" to "Fêtes traditionnelles",
            "legendes" to "Légendes & Récits"
        )
    }

    fun getHistoryArticles(): List<HistoryArticle> {
        return listOf(
            // 1. Les royaumes ivoiriens
            HistoryArticle(
                id = "hist_roy_1",
                categoryKey = "royaumes",
                categoryTitle = "Les royaumes ivoiriens",
                title = "Le Royaume Baoulé & L'Épopée de Sakassou",
                periodOrEra = "XVIIIe siècle (vers 1770)",
                summary = "L'exode du peuple Ashanti mené par la Reine Pokou depuis le Ghana jusqu'à la terre sacrée de Sakassou.",
                content = """
                    Au début du XVIIIe siècle, une querelle de succession éclate à la cour royale Ashanti de Kumasi au Ghana. La princesse Abla Pokou, nièce du roi Osei Tutu, choisit de fuir vers l'ouest avec sa suite pour préserver son peuple de la guerre civile.
                    
                    Traqués par leurs poursuivants, les fugitifs arrivent au bord du fleuve Comoé déchaîné et en crue. Aucun moyen de traverser. Les devins consultés révèlent que les génies du fleuve réclament le sacrifice ultime : l'enfant royal. La Reine Pokou, avec un courage légendaire, livre son fils unique aux flots.
                    
                    Aussitôt, des hippopotames géants forment un pont naturel permettant la traversée du peuple. De l'autre côté de la rive, la reine effondrée prononce 'Bâ-ouli', ce qui signifie 'L'enfant est mort' en langue Akan, donnant ainsi son nom au peuple Baoulé. Le royaume fixa sa capitale spirituelle à Sakassou.
                """.trimIndent(),
                keyFacts = listOf(
                    "Fondatrice : Reine Abla Pokou",
                    "Capitale spirituelle : Sakassou (Région du Gbêkê)",
                    "Symbole : Le masque Goly et les sièges royaux sculptés en or",
                    "Lieu du sacrifice : Fleuve Comoé"
                ),
                location = "Sakassou & Région du Bélier"
            ),
            HistoryArticle(
                id = "hist_roy_2",
                categoryKey = "royaumes",
                categoryTitle = "Les royaumes ivoiriens",
                title = "L'Empire de Kong & La Dynastie Ouattara",
                periodOrEra = "XVIIe - XIXe siècle",
                summary = "Puissant empire marchand islamisé qui contrôlait les routes de la noix de kola et de l'or en Afrique de l'Ouest.",
                content = """
                    Fondé par Sekou Ouattara au début du XVIIIe siècle, l'Empire de Kong devint le cœur économique et intellectuel des savanes septentrionales. Situé à la croisée des chemins caravaniers reliant le fleuve Niger à la forêt guinéenne, Kong rayonnait par ses universités coraniques et son architecture en banco de style soudanais.
                    
                    Les marchands Dioulas y échangeaient l'or des mines de Bouna, le sel du Sahara, les toiles tissées Sénoufo et la noix de kola de la forêt. L'empire maintint sa puissance jusqu'à la fin du XIXe siècle.
                """.trimIndent(),
                keyFacts = listOf(
                    "Fondateur : Sekou Ouattara",
                    "Capitale : Kong (Région du Tchologo)",
                    "Héritage : Mosquée centenaire de Kong restaurée",
                    "Réseau marchand : Les commerçants Dioulas"
                ),
                location = "Kong, Région du Tchologo"
            ),
            HistoryArticle(
                id = "hist_roy_3",
                categoryKey = "royaumes",
                categoryTitle = "Les royaumes ivoiriens",
                title = "Le Royaume Agni de l'Indénié & du Sanwi",
                periodOrEra = "XVIIIe siècle à nos jours",
                summary = "Des royaumes structurés dotés d'un protocole royal raffiné, siégeant à Abengourou et Krinjabo.",
                content = """
                    Issus du grand groupe d'immigration Akan, les Agnis établirent les royaumes du Sanwi (capitale Krinjabo) et de l'Indénié (capitale Abengourou). Dirigés par un Roi entouré de dignitaires et de porte-cannes aux insignes d'or, ces royaumes possèdent une cour royale hautement codifiée et un trésor d'or preserved dans les lieux sacrés.
                """.trimIndent(),
                keyFacts = listOf(
                    "Capitales : Krinjabo (Sanwi) & Abengourou (Indénié)",
                    "Insigne : Porte-canne d'or et trône Ashanti",
                    "Tradition : La fête des ignames"
                ),
                location = "Abengourou & Aboisso"
            ),

            // 2. Les peuples et leurs origines
            HistoryArticle(
                id = "hist_peup_1",
                categoryKey = "peuples",
                categoryTitle = "Peuples & Origines",
                title = "Les Quatre Grands Groupes Ethniques de Côte d'Ivoire",
                periodOrEra = "Mouvements migratoires XVe - XIXe siècle",
                summary = "La Côte d'Ivoire réunit plus de 60 ethnies réparties en quatre grandes familles linguistiques et culturelles.",
                content = """
                    La Côte d'Ivoire est une mosaïque culturelle harmonieuse composée de 4 grands groupes éthno-culturels :
                    
                    1. **Le groupe Akan (Est et Centre)** : Comprend les Baoulé, Agni, Attié, Ébrié, Abouré, Alladian. Célèbres pour leur organisation matriarcale et la royauté de l'or.
                    2. **Le groupe Gur / Voltaïque (Nord)** : Comprend les Sénoufo, Lobi, Koulango. Artisans hors pair de la sculpture sur bois et de la culture du coton.
                    3. **Le groupe Krou (Sud-Ouest)** : Comprend les Bété, Guéré, Wè, Dida, Bakwé. Peuple guerrier et poétique de la forêt dense.
                    4. **Le groupe Mandé (Nord-Ouest et Ouest)** : Comprend les Malinké/Dioula, Dan (Yacouba), Gouro, Toura. Célèbres pour leurs masques et leur sens du commerce.
                """.trimIndent(),
                keyFacts = listOf(
                    "Akans (Centre/Est) : Baoulé, Agni, Ébrié",
                    "Gur (Nord) : Sénoufo, Lobi",
                    "Krous (Ouest/Sud-Ouest) : Bété, Guéré, Dida",
                    "Mandés (Nord-Ouest/Ouest) : Dioula, Dan, Gouro"
                )
            ),

            // 3. Les traditions
            HistoryArticle(
                id = "hist_trad_1",
                categoryKey = "traditions",
                categoryTitle = "Traditions",
                title = "La Sortie du Masque Zaouli du Peuple Gouro",
                periodOrEra = "Patrimoine Culturel Immatériel de l'UNESCO",
                summary = "Inscrit à l'UNESCO, le Zaouli est une danse spectaculaire combinant masque sculpté, finesse rythmique et prouesses physiques.",
                content = """
                    Créé dans les années 1950 dans le pays Gouro (région de la Marahoué), le Zaouli est à la fois une forme d'art, un hommage à la beauté féminine et un divertissement populaire. Le danseur, portant un masque finement peint surmonté d'animaux ou de personnages, exécute des pas de pieds extrêmement rapides sur le rythme frénétique des tambours.
                """.trimIndent(),
                keyFacts = listOf(
                    "Origine : Peuple Gouro (Zuénoula, Bouaflé)",
                    "Reconnaissance : Patrimoine UNESCO depuis 2017",
                    "Caractéristique : Mouvement de pieds hyper-rapide"
                ),
                location = "Région de la Marahoué"
            ),

            // 4. Les coutumes
            HistoryArticle(
                id = "hist_cout_1",
                categoryKey = "coutumes",
                categoryTitle = "Coutumes",
                title = "La Dot Traditionnelle (Le Kôkôkô)",
                periodOrEra = "Ancestral & Contemporain",
                summary = "Cérémonie d'alliance sacrée scellant l'union solennelle de deux familles devant les anciens.",
                content = """
                    En Côte d'Ivoire, le mariage traditionnel ou 'Dot' précède toujours le mariage civil. La famille du marié se rend au domicile de la mariée munie de liqueurs, de pièces de tissu pagne wax ou Kita (Kente), de bijoux en or et d'une enveloppe symbolique. Les porte-paroles échangent proverbes et récits historiques avant d'accorder la bénédiction des ancêtres.
                """.trimIndent(),
                keyFacts = listOf(
                    "Ingrédients : Pagnes Kita/Wax, liqueurs, bijoux",
                    "Rôle : Alliance entre deux familles et clans",
                    "Nom baoulé : Le Kôkôkô (frapper à la porte)"
                )
            ),

            // 5. Les langues
            HistoryArticle(
                id = "hist_lang_1",
                categoryKey = "langues",
                categoryTitle = "Langues locales",
                title = "Richesse des Langues Ivoiriennes & Le Nouchi",
                periodOrEra = "Patrimoine Linguistique Vivant",
                summary = "Du Baoulé au Dioula, du Bété au Sénoufo, complétés par l'argot urbain Nouchi devenu un symbole culturel mondial.",
                content = """
                    La Côte d'Ivoire compte plus de 60 langues nationales vivantes. Le Dioula sert de langue commerciale dans tout le Nord et l'Ouest, tandis que le Baoulé est largement parlé dans le Centre.
                    
                    Dans les années 1980, les jeunes d'Abidjan ont créé le 'Nouchi', un argot urbain vibrant mélangeant le Français, le Dioula, le Baoulé, le Bété et l'Anglais. Aujourd'hui, le Nouchi est chanté par les artistes de Zouglou et de Coupe-Décalé et exporté à l'international!
                """.trimIndent(),
                keyFacts = listOf(
                    "Langues principales : Baoulé, Dioula, Bété, Sénoufo, Agni",
                    "Argot National : Le Nouchi d'Abidjan",
                    "Langue officielle : Le Français"
                )
            ),

            // 6. Les personnages historiques
            HistoryArticle(
                id = "hist_pers_1",
                categoryKey = "personnages",
                categoryTitle = "Personnages historiques",
                title = "Félix Houphouët-Boigny, Le Père de la Nation",
                periodOrEra = "1905 - 1993",
                summary = "Médecin, député, ministre d'État français et 1er Président de la République de Côte d'Ivoire.",
                content = """
                    Né à Yamoussoukro en 1905, Félix Houphouët-Boigny fonde le Syndicat Agricole Africain en 1944 pour défendre les planteurs locaux contre le travail forcé. Député à l'Assemblée Nationale française, il fait voter la loi Houphouët-Boigny abolissant le travail forcé dans les colonies en 1946.
                    
                    Le 7 Août 1960, il proclame l'Indépendance de la Côte d'Ivoire et bâtit durant plus de 30 ans un modèle de stabilité, de développement agricole et de paix salué dans le monde entier sous le nom de 'Miracle Ivoirien'.
                """.trimIndent(),
                keyFacts = listOf(
                    "Période de présidence : 1960 - 1993",
                    "Abolition du travail forcé : Loi de 1946",
                    "Citation célèbre : 'La Paix n'est pas un vain mot, c'est un comportement.'"
                ),
                location = "Yamoussoukro"
            ),
            HistoryArticle(
                id = "hist_pers_2",
                categoryKey = "personnages",
                categoryTitle = "Personnages historiques",
                title = "La Reine Abla Pokou",
                periodOrEra = "XVIIIe siècle",
                summary = "La souveraine héroïque qui sacrifia son fils pour sauver le peuple Baoulé.",
                content = """
                    Symbole suprême du leadership féminin africain, la Reine Pokou est vénérée dans toute la Côte d'Ivoire comme l'incarnation du don de soi, de la dignité et de la protection du peuple.
                """.trimIndent(),
                keyFacts = listOf(
                    "Titre : Sovereign du peuple Baoulé",
                    "Héritage : Unification du Centre de la Côte d'Ivoire"
                )
            ),

            // 7. Les grands événements
            HistoryArticle(
                id = "hist_eve_1",
                categoryKey = "evenements",
                categoryTitle = "Grands événements",
                title = "La Proclamation de l'Indépendance (7 Août 1960)",
                periodOrEra = "7 Août 1960",
                summary = "Le jour historique où la Côte d'Ivoire devint un État souverain et indépendant.",
                content = """
                    Dans la nuit du 6 au 7 Août 1960 à Abidjan, devant l'Assemblée Nationale, Félix Houphouët-Boigny prononce le discours fondateur : 'En vertu du droit inaliénable qu'a tout peuple de disposer de lui-même, je proclame solennellement l'Indépendance de la Côte d'Ivoire!'
                """.trimIndent(),
                keyFacts = listOf(
                    "Date : 7 Août 1960",
                    "Drapeau : Orange - Blanc - Vert",
                    "Hymne National : L'Abidjanaise"
                )
            ),

            // 8. Les monuments historiques
            HistoryArticle(
                id = "hist_mon_1",
                categoryKey = "monuments",
                categoryTitle = "Monuments historiques",
                title = "La Cathédrale Saint-Paul d'Abidjan",
                periodOrEra = "Inaugurée en 1985",
                summary = "Structure futuriste conçue par l'architecte Aldo Spirito et bénie par le Pape Jean-Paul II.",
                content = """
                    Surplombant la lagune Ébrié depuis la colline du Plateau, la Cathédrale Saint-Paul frappe l'esprit par sa gigantesque croix inclinée reliée à la nef par sept haubans métalliques symbolisant les sept sacraments. Ses vitraux géants retracent l'histoire de l'évangélisation en Côte d'Ivoire.
                """.trimIndent(),
                keyFacts = listOf(
                    "Architecte : Aldo Spirito",
                    "Bénédiction : Pape Jean-Paul II le 10 août 1985",
                    "Hauteur de la croix : 70 mètres"
                ),
                location = "Plateau, Abidjan"
            ),

            // 9. Les sites classés UNESCO
            HistoryArticle(
                id = "hist_site_1",
                categoryKey = "sites_classes",
                categoryTitle = "Sites classés UNESCO",
                title = "La Ville Historique de Grand-Bassam",
                periodOrEra = "Classée au Patrimoine Mondial de l'UNESCO",
                summary = "Première capitale coloniale de la Côte d'Ivoire (1893-1900), exemple remarquable d'urbanisme du XIXe siècle.",
                content = """
                    Située entre la lagune Ébrié et le Golfe de Guinée, Grand-Bassam conserve le charme nostalgique du Quartier France avec ses demeures à varangues en bois, l'ancien Palais Gouvernemental transformé en Musée du Costume, et ses allées bordées de cocotiers.
                """.trimIndent(),
                keyFacts = listOf(
                    "Inscription UNESCO : 2012",
                    "Rôle historique : 1ère capitale de la Côte d'Ivoire",
                    "Événement phare : Le festival culturel de l'Abissa"
                ),
                location = "Grand-Bassam, Région du Sud-Comoé"
            ),

            // 10. Les fêtes traditionnelles
            HistoryArticle(
                id = "hist_fete_1",
                categoryKey = "fetes",
                categoryTitle = "Fêtes traditionnelles",
                title = "L'Abissa de Grand-Bassam",
                periodOrEra = "Chaque année fin octobre / début novembre",
                summary = "Grand festival de purification, de pardon et de réconciliation du peuple N'Zima Kôtôkô.",
                content = """
                    Pendant deux semaines, la cour royale de Grand-Bassam résonne du son du tambour sacré 'Edo-N'gbolé'. L'Abissa est une période où toutes les barrières sociales s'effacent : la parole est libre, la critique constructive est autorisée même envers le Roi, permettant de purifier la communauté avant le nouvel an N'Zima.
                """.trimIndent(),
                keyFacts = listOf(
                    "Peuple : N'Zima Kôtôkô",
                    "Lieu : Quartier France de Grand-Bassam",
                    "Symbole : Le tambour sacré Edo-N'gbolé"
                )
            ),

            // 11. Les légendes et récits ivoiriens
            HistoryArticle(
                id = "hist_leg_1",
                categoryKey = "legendes",
                categoryTitle = "Légendes & Récits",
                title = "La Légende du Génie de la Lagune Ébrié",
                periodOrEra = "Récit Ancestral",
                summary = "Le récit mythique des protecteurs invisibles des eaux d'Abidjan et des pêcheurs traditionnels.",
                content = """
                    Selon les anciens d'Akouédo et de Blockhauss, la lagune Ébrié est protégée par Mami Wata et les génies tutélaires de l'eau. Avant de jeter leurs filets à l'aube, les pêcheurs Ébrié offraient des libations de vin de palme pour obtenir des prises abondantes et des eaux calmes.
                """.trimIndent(),
                keyFacts = listOf(
                    "Origine : Peuple Ébrié (Tchaman)",
                    "Lieu : Lagune Ébrié d'Abidjan",
                    "Valeur : Respect de l'écosystème lagunaire"
                )
            )
        )
    }
}
