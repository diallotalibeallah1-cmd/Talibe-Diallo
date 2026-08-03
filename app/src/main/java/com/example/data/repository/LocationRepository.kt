package com.example.data.repository

import com.example.data.model.PointOfInterest
import com.example.data.model.RegionInfo

class LocationRepository {

    fun getAllRegions(): List<RegionInfo> {
        return listOf(
            // 1. District Autonome d'Abidjan
            RegionInfo(
                id = "reg_abidjan",
                name = "District Autonome d'Abidjan",
                district = "District Autonome",
                chefLieu = "Abidjan (Plateau / Cocody)",
                description = "Capitale économique et perle des lagunes réunissant 13 communes dynamiques et cosmopolites.",
                populationApprox = "5 600 000 hab.",
                surfaceArea = "2 119 km²",
                townsAndVillages = listOf("Cocody", "Plateau", "Yopougon", "Treichville", "Marcory", "Koumassi", "Adjamé", "Abobo", "Attécoubé", "Port-Bouët", "Bingerville", "Anyama", "Songon"),
                communes = listOf("Cocody", "Plateau", "Yopougon", "Treichville", "Marcory", "Koumassi", "Adjamé", "Abobo", "Attécoubé", "Port-Bouët", "Bingerville", "Anyama", "Songon"),
                villagesAndQuartiers = listOf("Riviera 2, 3, 4 & Golf", "Deux Plateaux Vallons", "Zone 4 C", "Bietry", "Siporex", "Toit Rouge", "Anono", "M'Pouto", "Akouédo", "Abatta"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_1", "Cathédrale Saint-Paul d'Abidjan", "Sites Touristiques", "Chef-d'œuvre architectural moderne dominant la lagune Ébrié.", "Plateau, Abidjan", "5.3262, -4.0198", 4.9),
                    PointOfInterest("poi_2", "Parc National du Banco", "Sites Touristiques", "Forêt primaire sacrée de 3 000 hectares en plein cœur d'Abidjan.", "Attécoubé / Yopougon", "5.3888, -4.0531", 4.8),
                    PointOfInterest("poi_3", "Hôtel Sofitel Abidjan Hôtel Ivoire", "Hôtels & Hébergements", "Complexe hôtelier 5 étoiles légendaire avec tour panoramique et patinoire.", "Cocody Boulevard Hassan II", "5.3275, -3.9986", 4.9),
                    PointOfInterest("poi_4", "Maquis Le Val D'Isère", "Restaurants & Maquis", "Gastronomie ivoirienne raffinée : Kedjenou, Poisson braisé et Attiéké.", "Cocody Cité des Arts", "5.3522, -3.9877", 4.7),
                    PointOfInterest("poi_5", "CHU de Cocody", "Hôpitaux & Santé", "Grand centre hospitalier universitaire de référence nationale.", "Cocody Saint-Jean", "5.3508, -3.9890", 4.5),
                    PointOfInterest("poi_6", "Préfecture de Police d'Abidjan", "Sécurité & Commissariats", "Commandement général et délivrance des pièces officielles.", "Abobo Gare / Plateau", "5.3201, -4.0120", 4.4),
                    PointOfInterest("poi_7", "Université Félix Houphouët-Boigny", "Écoles & Universités", "Plus grande université publique de Côte d'Ivoire fondée en 1964.", "Cocody Campus", "5.3444, -3.9881", 4.8),
                    PointOfInterest("poi_8", "Grand Marché de Treichville", "Marchés Traditionnels", "Grand marché coloré célèbre pour ses tissus, épices et artisanat.", "Treichville Boulevard Nanan Yamousso", "5.3021, -4.0042", 4.7),
                    PointOfInterest("poi_9", "Gare Routière Utb Adjamé", "Gares Routières & Transports", "Gare centrale interurbaine desservant toutes les régions de CI.", "Adjamé Renault", "5.3580, -4.0210", 4.6),
                    PointOfInterest("poi_10", "Aéroport International Félix Houphouët-Boigny", "Administrations", "Principal hub aérien d'Afrique de l'Ouest.", "Port-Bouët", "5.2612, -3.9260", 4.9)
                )
            ),

            // 2. District Autonome de Yamoussoukro
            RegionInfo(
                id = "reg_yamoussoukro",
                name = "District Autonome de Yamoussoukro",
                district = "District Autonome",
                chefLieu = "Yamoussoukro",
                description = "Capitale politique et administrative de la Côte d'Ivoire, patrie de Félix Houphouët-Boigny.",
                populationApprox = "360 000 hab.",
                surfaceArea = "3 500 km²",
                townsAndVillages = listOf("Yamoussoukro", "Attiégouakro"),
                communes = listOf("Yamoussoukro", "Attiégouakro"),
                villagesAndQuartiers = listOf("N'Gokro", "Subiakro", "Sémian", "Kami", "Kossou", "Quartier Habitat", "Dioulabougou", "Morofé"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_y1", "Basilique Notre-Dame de la Paix", "Sites Touristiques", "Plus grand édifice religieux chrétien au monde, dôme majestueux.", "Route de Bouaflé", "6.8111, -5.2961", 5.0),
                    PointOfInterest("poi_y2", "Lac aux Caïmans du Palais Présidentiel", "Sites Touristiques", "Lac sacré abritant les caïmans sacrés de la présidence.", "Palais Présidentiel", "6.8192, -5.2783", 4.8),
                    PointOfInterest("poi_y3", "INP-HB (Institut Félix Houphouët-Boigny)", "Écoles & Universités", "Pôle d'excellence d'enseignement supérieur technique et scientifique.", "BP 1093 Yamoussoukro", "6.8601, -5.2502", 4.9),
                    PointOfInterest("poi_y4", "Hôtel Président Yamoussoukro", "Hôtels & Hébergements", "Hôtel de luxe doté d'un restaurant panoramique tournant à 360°.", "Quartier Habitat", "6.8123, -5.2711", 4.6),
                    PointOfInterest("poi_y5", "CHR de Yamoussoukro", "Hôpitaux & Santé", "Centre hospitalier régional moderne desservant la région.", "Centre-Ville Yamoussoukro", "6.8140, -5.2800", 4.5),
                    PointOfInterest("poi_y6", "Gare Routière UTB Yamoussoukro", "Gares Routières & Transports", "Terminal principal des cars vers Abidjan, Bouaké et Korhogo.", "Quartier Dioulabougou", "6.8170, -5.2750", 4.6)
                )
            ),

            // 3. San-Pédro
            RegionInfo(
                id = "reg_sanpedro",
                name = "Région du San-Pédro",
                district = "District du Bas-Sassandra",
                chefLieu = "San-Pédro",
                description = "2ème port économique du pays et 1er port mondial d'exportation du cacao, bordé de plages somptueuses.",
                populationApprox = "830 000 hab.",
                surfaceArea = "12 790 km²",
                townsAndVillages = listOf("San-Pédro", "Grand-Béréby", "Tabou"),
                communes = listOf("San-Pédro", "Grand-Béréby", "Tabou"),
                villagesAndQuartiers = listOf("Gabo", "Doba", "Grabo", "Quartier Bardot", "Cité Portuaire"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_sp1", "Port Autonome de San-Pédro", "Administrations", "Infrastructures portuaires majeures dédiées au cacao.", "Zone Portuaire", "4.7478, -6.6341", 4.8),
                    PointOfInterest("poi_sp2", "Baie des Sirènes de Grand-Béréby", "Sites Touristiques", "Plage paradisiaque aux eaux cristallines et sable fin.", "Grand-Béréby", "4.6461, -6.9202", 5.0),
                    PointOfInterest("poi_sp3", "Hôtel Sophia San-Pédro", "Hôtels & Hébergements", "Établissement hôtelier élégant en bord de mer.", "Quartier Cité", "4.7501, -6.6280", 4.7),
                    PointOfInterest("poi_sp4", "CHR de San-Pédro", "Hôpitaux & Santé", "Grand hôpital de référence de la côte Ouest.", "Bardot San-Pédro", "4.7600, -6.6400", 4.5)
                )
            ),

            // 4. Tonkpi (Man)
            RegionInfo(
                id = "reg_tonkpi",
                name = "Région du Tonkpi (Man)",
                district = "District des Montagnes",
                chefLieu = "Man",
                description = "Pays des 18 Montagnes, fameux pour ses cascades d'eau fraîche, ses ponts de lianes et ses masques sacrés.",
                populationApprox = "990 000 hab.",
                surfaceArea = "12 282 km²",
                townsAndVillages = listOf("Man", "Danané", "Biankouma", "Zouan-Hounien", "Sipilou"),
                communes = listOf("Man", "Danané", "Biankouma", "Zouan-Hounien", "Sipilou", "Logoualé"),
                villagesAndQuartiers = listOf("Gbêpleu", "Lieupleu", "Mahapleu", "Kouably", "Sangouiné"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_m1", "La Cascade de Man & Mont Tonkpi", "Sites Touristiques", "Cascade naturelle rafraîchissante sous la canopée des montagnes.", "Route du Mt Tonkpi", "7.4111, -7.5610", 4.9),
                    PointOfInterest("poi_m2", "Pont de Lianes Sacré de Lieupleu", "Sites Touristiques", "Pont suspendu traditionnel tressé en lianes en une nuit par les initiés.", "Danané Lieupleu", "7.2601, -8.1502", 5.0),
                    PointOfInterest("poi_m3", "Forêt Sacrée des Singes de Gbêpleu", "Sites Touristiques", "Sanctuaire abritant les singes babouins sacrés à la lisière de Man.", "Gbêpleu Man", "7.4002, -7.5488", 4.7),
                    PointOfInterest("poi_m4", "Hôtel Les Cascades de Man", "Hôtels & Hébergements", "Hôtel historique surplombant la vallée verdoyante.", "Quartier Domoraud", "7.4120, -7.5500", 4.6)
                )
            ),

            // 5. Gbêkê (Bouaké)
            RegionInfo(
                id = "reg_gbeke",
                name = "Région du Gbêkê (Bouaké)",
                district = "District de la Vallée du Bandama",
                chefLieu = "Bouaké",
                description = "Carrefour commercial et culturel du centre du pays, réputé pour son carnaval, son textile et son kénédougou.",
                populationApprox = "1 010 000 hab.",
                surfaceArea = "9 130 km²",
                townsAndVillages = listOf("Bouaké", "Sakassou", "Béoumi", "Botro"),
                communes = listOf("Bouaké", "Sakassou", "Béoumi", "Botro", "Diabo", "Brobo"),
                villagesAndQuartiers = listOf("Koko", "Ahougnansou", "Nimbo", "Belleville", "Air France", "Languibouo"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_b1", "Grand Marché de Bouaké", "Marchés Traditionnels", "Le plus grand marché couvert d'Afrique de l'Ouest.", "Centre-Ville Bouaké", "7.6892, -5.0310", 4.8),
                    PointOfInterest("poi_b2", "Palais Royal de Sakassou (Royaume Baoulé)", "Sites Touristiques", "Siège historique et spirituel du Royaume Baoulé et de la Reine Pokou.", "Sakassou", "7.4520, -5.2911", 4.9),
                    PointOfInterest("poi_b3", "Stade de la Paix de Bouaké", "Sites Touristiques", "Stade international rénové pour la CAN de 40 000 places.", "Quartier Belleville", "7.6980, -5.0210", 4.9),
                    PointOfInterest("poi_b4", "CHU de Bouaké", "Hôpitaux & Santé", "Centre hospitalier universitaire du centre de la Côte d'Ivoire.", "Quartier Ahougnansou", "7.6850, -5.0250", 4.6),
                    PointOfInterest("poi_b5", "Université Alassane Ouattara", "Écoles & Universités", "Grand campus universitaire du centre.", "Campus 1 & 2 Bouaké", "7.6710, -5.0120", 4.7)
                )
            ),

            // 6. Poro (Korhogo)
            RegionInfo(
                id = "reg_poro",
                name = "Région du Poro (Korhogo)",
                district = "District des Savanes",
                chefLieu = "Korhogo",
                description = "Capitale du Nord, terre du peuple Sénoufo, des tisserands de Waraniéné et du bois sacré du Poro.",
                populationApprox = "760 000 hab.",
                surfaceArea = "13 400 km²",
                townsAndVillages = listOf("Korhogo", "Dikodougou", "M'Bengué", "Sinématiali"),
                communes = listOf("Korhogo", "Dikodougou", "M'Bengué", "Sinématiali"),
                villagesAndQuartiers = listOf("Waraniéné", "Fakaha", "Niofoin", "Koko Korhogo", "Petit Paris"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_k1", "Mont Korhogo & Rochers Sacrés", "Sites Touristiques", "Relief granitique offrant une vue panoramique exceptionnelle.", "Korhogo Nord", "9.4601, -5.6310", 4.8),
                    PointOfInterest("poi_k2", "Village des Tisserands de Waraniéné", "Sites Touristiques", "Artisanat traditionnel du pagne Sénoufo tissé à la main.", "Waraniéné", "9.4210, -5.6520", 4.9),
                    PointOfInterest("poi_k3", "Toiles Peintes de Fakaha", "Sites Touristiques", "Atelier traditionnel de toiles d'écorce peintes visité par Picasso.", "Fakaha", "9.5801, -5.5100", 4.8),
                    PointOfInterest("poi_k4", "CHR de Korhogo", "Hôpitaux & Santé", "Grand centre de soins de référence du Nord.", "Centre Korhogo", "9.4580, -5.6290", 4.5)
                )
            ),

            // 7. Sud-Comoé (Grand-Bassam / Assinie)
            RegionInfo(
                id = "reg_sudcomoe",
                name = "Région du Sud-Comoé (Grand-Bassam)",
                district = "District de la Comoé",
                chefLieu = "Aboisso / Grand-Bassam",
                description = "Première capitale historique classée UNESCO, célèbre pour ses plages, l'Abissa et la station balnéaire d'Assinie.",
                populationApprox = "640 000 hab.",
                surfaceArea = "7 250 km²",
                townsAndVillages = listOf("Grand-Bassam", "Aboisso", "Assinie-Mafia", "Adiaké", "Bonoua"),
                communes = listOf("Grand-Bassam", "Aboisso", "Assinie-Mafia", "Adiaké", "Bonoua", "Tiapoum"),
                villagesAndQuartiers = listOf("Quartier France UNESCO", "Assouindé", "Frambo", "Ehuikro", "Mafia"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_sc1", "Quartier France de Grand-Bassam (UNESCO)", "Sites Touristiques", "Architecture coloniale préservée au bord de l'océan.", "Grand-Bassam Centre", "5.2010, -3.7310", 5.0),
                    PointOfInterest("poi_sc2", "Plages & Lagune d'Assinie-Mafia", "Sites Touristiques", "Station balnéaire internationale d'exception.", "Assinie-Mafia", "5.1502, -3.2801", 5.0),
                    PointOfInterest("poi_sc3", "Musée National du Costume de Grand-Bassam", "Sites Touristiques", "Exposition permanente des tenues royales et parures traditionnelles.", "Quartier France", "5.2045, -3.7340", 4.8),
                    PointOfInterest("poi_sc4", "Coumoé Beach Resort Assinie", "Hôtels & Hébergements", "Établissement hôtelier de luxe pieds dans l'eau.", "Assinie KM 12", "5.1480, -3.2650", 4.9)
                )
            ),

            // 8. Haut-Sassandra (Daloa)
            RegionInfo(
                id = "reg_hautsassandra",
                name = "Région du Haut-Sassandra (Daloa)",
                district = "District Sassandra-Marahoué",
                chefLieu = "Daloa",
                description = "Épicentre de la boucle du cacao et 3ème agglomération démographique du pays.",
                populationApprox = "1 430 000 hab.",
                surfaceArea = "15 200 km²",
                townsAndVillages = listOf("Daloa", "Issia", "Vavoua", "Zoukougbeu"),
                communes = listOf("Daloa", "Issia", "Vavoua", "Zoukougbeu", "Saïoua", "Bediala"),
                villagesAndQuartiers = listOf("Lobia", "Tazibouo", "Garage de Man", "Gbeuliville"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_hs1", "Rochers d'Issia (Les Mamelles d'Issia)", "Sites Touristiques", "Formations rocheuses granitiques sacrées en pays Bété.", "Issia", "6.4920, -6.5820", 4.7),
                    PointOfInterest("poi_hs2", "CHR de Daloa", "Hôpitaux & Santé", "Centre hospitalier régional de grande capacité.", "Centre-Ville Daloa", "6.8780, -6.4480", 4.5),
                    PointOfInterest("poi_hs3", "Université Jean Lorougnon Guédé", "Écoles & Universités", "Université spécialisée en agroforesterie et environnement.", "BP 150 Daloa", "6.8920, -6.4350", 4.8)
                )
            ),

            // 9. Indénié-Djuablin (Abengourou)
            RegionInfo(
                id = "reg_indenie",
                name = "Région de l'Indénié-Djuablin",
                district = "District de la Comoé",
                chefLieu = "Abengourou",
                description = "Royaume Agni Indénié riche en histoire royale, parures en or et cacao.",
                populationApprox = "560 000 hab.",
                surfaceArea = "6 900 km²",
                townsAndVillages = listOf("Abengourou", "Agnibilékrou", "Bétié"),
                communes = listOf("Abengourou", "Agnibilékrou", "Bétié"),
                villagesAndQuartiers = listOf("Zaranou", "Aniassué", "Ebilassokro", "Quartier Château"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_ind1", "Palais Royal d'Abengourou", "Sites Touristiques", "Résidence du Roi Agni avec musée des attributs royaux en or.", "Quartier Château Abengourou", "6.7291, -3.4960", 4.9),
                    PointOfInterest("poi_ind2", "Cour Royale de Zaranou", "Sites Touristiques", "Patrimoine Agni conservé depuis le XVIIIe siècle.", "Zaranou", "6.5101, -3.3800", 4.7)
                )
            ),

            // 10. Cavally (Guiglo)
            RegionInfo(
                id = "reg_cavally",
                name = "Région du Cavally (Guiglo)",
                district = "District des Montagnes",
                chefLieu = "Guiglo",
                description = "Porte d'entrée majeure du Parc National de Taï et terre de traditions Wê.",
                populationApprox = "470 000 hab.",
                surfaceArea = "11 300 km²",
                townsAndVillages = listOf("Guiglo", "Toulepleu", "Taï", "Blolequin"),
                communes = listOf("Guiglo", "Toulepleu", "Taï", "Blolequin"),
                villagesAndQuartiers = listOf("Zagné", "Néagbo", "Bazo", "Kéibly"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_cv1", "Parc National de Taï (UNESCO)", "Sites Touristiques", "Dernier grand vestige de la forêt primaire d'Afrique de l'Ouest abritant chimpanzés et hippopotames pygmées.", "Taï / Guiglo", "5.7500, -7.3300", 5.0)
                )
            ),

            // 11. Agnéby-Tiassa (Agboville)
            RegionInfo(
                id = "reg_agneby",
                name = "Région de l'Agnéby-Tiassa",
                district = "District des Lagunes",
                chefLieu = "Agboville",
                description = "Région riche en histoire ferroviaire, forêts et traversée par le fleuve Bandama à Tiassalé.",
                populationApprox = "605 000 hab.",
                surfaceArea = "9 080 km²",
                townsAndVillages = listOf("Agboville", "Sikensi", "Tiassalé", "Taabo"),
                communes = listOf("Agboville", "Sikensi", "Tiassalé", "Taabo"),
                villagesAndQuartiers = listOf("N'Douci", "Bécédi", "Azaguié", "Rubino"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_ag1", "Pont de Tiassalé sur le Fleuve Bandama", "Sites Touristiques", "Pont historique et site ornithologique d'exception.", "Tiassalé Centre", "5.8980, -4.8210", 4.7),
                    PointOfInterest("poi_ag2", "Barrage Hydroélectrique de Taabo", "Administrations", "Infrastructure majeure de production d'énergie nationale.", "Taabo", "6.2410, -5.0850", 4.8)
                )
            ),

            // 12. Bafing (Touba)
            RegionInfo(
                id = "reg_bafing",
                name = "Région du Bafing (Touba)",
                district = "District du Woroba",
                chefLieu = "Touba",
                description = "Pays Mahou réputé pour ses montagnes, ses danses de masques échassiers et l'artisanat du cuir.",
                populationApprox = "230 000 hab.",
                surfaceArea = "8 650 km²",
                townsAndVillages = listOf("Touba", "Koro", "Ouaninou"),
                communes = listOf("Touba", "Koro", "Ouaninou"),
                villagesAndQuartiers = listOf("Booko", "Guintégué", "Fouenan"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_baf1", "Rochers Sacrés et Masques Échassiers de Touba", "Sites Touristiques", "Danses traditionnelles spectaculaires des échassiers Mahou.", "Touba Nord", "8.2810, -7.6820", 4.8)
                )
            ),

            // 13. Bagoué (Boundiali)
            RegionInfo(
                id = "reg_bagoue",
                name = "Région de la Bagoué (Boundiali)",
                district = "District des Savanes",
                chefLieu = "Boundiali",
                description = "Terre du balafon Sénoufo, des artisans forgerons et des mines d'or de Tengréla.",
                populationApprox = "415 000 hab.",
                surfaceArea = "9 300 km²",
                townsAndVillages = listOf("Boundiali", "Kouto", "Tengréla"),
                communes = listOf("Boundiali", "Kouto", "Tengréla"),
                villagesAndQuartiers = listOf("Gbon", "Kolia", "Sikanse"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_bag1", "Mosquée Sudanaise de Kouto", "Sites Touristiques", "Architecture en banco de style soudanais classée patrimoine culturel.", "Kouto", "9.8910, -6.4120", 4.9)
                )
            ),

            // 14. Bélier (Toumodi)
            RegionInfo(
                id = "reg_belier",
                name = "Région du Bélier (Toumodi)",
                district = "District des Lacs",
                chefLieu = "Toumodi",
                description = "Carrefour stratégique du Baoulé sud avec Djékanou et Tiébissou.",
                populationApprox = "340 000 hab.",
                surfaceArea = "6 809 km²",
                townsAndVillages = listOf("Toumodi", "Djékanou", "Tiébissou"),
                communes = listOf("Toumodi", "Djékanou", "Tiébissou", "Didiovi"),
                villagesAndQuartiers = listOf("Kokoumbo", "Kpouèbo", "Molonou"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_bel1", "Tisserands du Pagne Baoulé de N'Gban", "Sites Touristiques", "Haut-lieu du tissage traditionnel du pagne Baoulé.", "Tiébissou", "7.1580, -5.2210", 4.8)
                )
            ),

            // 15. Béré (Mankono)
            RegionInfo(
                id = "reg_bere",
                name = "Région du Béré (Mankono)",
                district = "District du Woroba",
                chefLieu = "Mankono",
                description = "Cœur de la savane arborée du Woroba, connue pour sa culture d'anacarde et de coton.",
                populationApprox = "390 000 hab.",
                surfaceArea = "11 460 km²",
                townsAndVillages = listOf("Mankono", "Dianra", "Kounahiri"),
                communes = listOf("Mankono", "Dianra", "Kounahiri"),
                villagesAndQuartiers = listOf("Bouandougou", "Marandallah", "Tiénemborgui"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_ber1", "Marché Central à Anacarde de Mankono", "Marchés Traditionnels", "Grand marché de collecte de la noix de cajou.", "Mankono Centre", "8.0610, -6.1890", 4.6)
                )
            ),

            // 16. Bounkani (Bouna)
            RegionInfo(
                id = "reg_bounkani",
                name = "Région du Bounkani (Bouna)",
                district = "District de Zanzan",
                chefLieu = "Bouna",
                description = "Royaume traditionnel Lobi et Koulango, abritant la majeure partie du Parc National de la Comoé.",
                populationApprox = "320 000 hab.",
                surfaceArea = "22 000 km²",
                townsAndVillages = listOf("Bouna", "Doropo", "Nassian", "Tehini"),
                communes = listOf("Bouna", "Doropo", "Nassian", "Tehini"),
                villagesAndQuartiers = listOf("Varale", "Youndouo", "Kouloungo"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_bnk1", "Parc National de la Comoé (UNESCO)", "Sites Touristiques", "Plus grande réserve naturelle de savane d'Afrique de l'Ouest, éléphants et lions.", "Bouna / Comoé", "9.0500, -3.7500", 5.0)
                )
            ),

            // 17. Folon (Minignan)
            RegionInfo(
                id = "reg_folon",
                name = "Région du Folon (Minignan)",
                district = "District du Denguélé",
                chefLieu = "Minignan",
                description = "Région frontalière du Nord-Ouest réputée pour ses traditions guerrières Malinké et ses vergers d'mangues.",
                populationApprox = "110 000 hab.",
                surfaceArea = "7 220 km²",
                townsAndVillages = listOf("Minignan", "Kaniasso"),
                communes = listOf("Minignan", "Kaniasso"),
                villagesAndQuartiers = listOf("Sokouraba", "Tienko", "Goulia"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_fol1", "Mosquée Historique de Kaniasso", "Sites Touristiques", "Site religieux ancien d'architecture soudanaise.", "Kaniasso", "9.8120, -7.5310", 4.7)
                )
            ),

            // 18. Gbôklé (Sassandra)
            RegionInfo(
                id = "reg_gbokle",
                name = "Région du Gbôklé (Sassandra)",
                district = "District du Bas-Sassandra",
                chefLieu = "Sassandra",
                description = "Ancien comptoir colonial réputé pour ses falaises marines, ses embouchures de fleuve et ses poissons frais.",
                populationApprox = "400 000 hab.",
                surfaceArea = "7 025 km²",
                townsAndVillages = listOf("Sassandra", "Fresco"),
                communes = listOf("Sassandra", "Fresco"),
                villagesAndQuartiers = listOf("Poly-Plage", "Dagbego", "Grand-Drewin", "Abreby"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_gbk1", "Embouchure du Fleuve Sassandra & Plage de Poly", "Sites Touristiques", "Rencontre majestueuse du fleuve et de l'Océan Atlantique.", "Sassandra", "4.9520, -6.0880", 4.9)
                )
            ),

            // 19. Gontougo (Bondoukou)
            RegionInfo(
                id = "reg_gontougo",
                name = "Région du Gontougo (Bondoukou)",
                district = "District de Zanzan",
                chefLieu = "Bondoukou",
                description = "Ville aux mille mosquées, berceau du peuple Abron et carrefour commercial historique transsaharien.",
                populationApprox = "660 000 hab.",
                surfaceArea = "16 300 km²",
                townsAndVillages = listOf("Bondoukou", "Tanda", "Sandégué", "Koun-Fao", "Transua"),
                communes = listOf("Bondoukou", "Tanda", "Sandégué", "Koun-Fao", "Transua"),
                villagesAndQuartiers = listOf("Soko", "Sorobango", "Tabagne", "Laoudi-Ba"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_gon1", "Singe Sacré de Soko & Mosquée de Sorobango", "Sites Touristiques", "Singes sacrés protégés par la coutume et mosquée du XVe siècle.", "Soko 7km Bondoukou", "8.0410, -2.7820", 4.9)
                )
            ),

            // 20. Grands-Ponts (Dabou)
            RegionInfo(
                id = "reg_grandsponts",
                name = "Région des Grands-Ponts (Dabou)",
                district = "District des Lagunes",
                chefLieu = "Dabou",
                description = "Pays d'huile de palme, d'hévéa et des cités balnéaires lagunaires de Jacqueville et Grand-Lahou.",
                populationApprox = "360 000 hab.",
                surfaceArea = "2 870 km²",
                townsAndVillages = listOf("Dabou", "Jacqueville", "Grand-Lahou"),
                communes = listOf("Dabou", "Jacqueville", "Grand-Lahou"),
                villagesAndQuartiers = listOf("Toupah", "Lopou", "Toukouzou", "N'Djem"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_gp1", "Parc National d'Azagny (Grand-Lahou)", "Sites Touristiques", "Réserve lagunaire abritant éléphants de forêt et lamantins.", "Grand-Lahou", "5.2100, -4.8800", 4.8),
                    PointOfInterest("poi_gp2", "Plages de Jacqueville & Pont Philippe Yacé", "Sites Touristiques", "Destination balnéaire très populaire près d'Abidjan.", "Jacqueville", "5.2050, -4.4120", 4.9)
                )
            ),

            // 21. Guémon (Duékoué)
            RegionInfo(
                id = "reg_guemon",
                name = "Région du Guémon (Duékoué)",
                district = "District des Montagnes",
                chefLieu = "Duékoué",
                description = "Cœur de la forêt de l'Ouest, riche en cacao, café et culture Glaé.",
                populationApprox = "920 000 hab.",
                surfaceArea = "6 690 km²",
                townsAndVillages = listOf("Duékoué", "Bangolo", "Kouibly", "Facobly"),
                communes = listOf("Duékoué", "Bangolo", "Kouibly", "Facobly"),
                villagesAndQuartiers = listOf("Guinglo", "Bagohouo", "Dibobly"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_gue1", "Masques Glaé & Danses Traditionnelles de Bangolo", "Sites Touristiques", "Patrimoine spirituel et artistique ancestral de l'Ouest.", "Bangolo", "7.0120, -7.4810", 4.8)
                )
            ),

            // 22. Iffou (Daoukro)
            RegionInfo(
                id = "reg_iffou",
                name = "Région de l'Iffou (Daoukro)",
                district = "District des Lacs",
                chefLieu = "Daoukro",
                description = "Feuille de route agricole Baoulé N'zipri, fief d'Henri Konan Bédié.",
                populationApprox = "310 000 hab.",
                surfaceArea = "8 950 km²",
                townsAndVillages = listOf("Daoukro", "Prikro", "M'Bahiakro"),
                communes = listOf("Daoukro", "Prikro", "M'Bahiakro"),
                villagesAndQuartiers = listOf("Ananda", "Ouellé", "Anianou"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_iff1", "Carnaval International de Daoukro (CID)", "Sites Touristiques", "Grande fête culturelle annuelle du pays Iffou.", "Daoukro Centre", "7.0580, -3.9620", 4.8)
                )
            ),

            // 23. Kabadougou (Odienné)
            RegionInfo(
                id = "reg_kabadougou",
                name = "Région du Kabadougou (Odienné)",
                district = "District du Denguélé",
                chefLieu = "Odienné",
                description = "Royaume légendaire du Kabadougou au pied du Mont Kourourou, patrie de Vakaba Touré.",
                populationApprox = "290 000 hab.",
                surfaceArea = "13 800 km²",
                townsAndVillages = listOf("Odienné", "Samatiguila", "Seydougou", "Gbéléban", "Madinani"),
                communes = listOf("Odienné", "Samatiguila", "Seydougou", "Gbéléban", "Madinani"),
                villagesAndQuartiers = listOf("Dioulabougou", "Karragoua", "Tiémé"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_kab1", "Mont Torakorou & Tombeau de Vakaba Touré", "Sites Touristiques", "Mémorial historique du fondateur du Royaume du Kabadougou.", "Odienné Centre", "9.5080, -7.5610", 4.8)
                )
            ),

            // 24. Lôh-Djiboua (Divo)
            RegionInfo(
                id = "reg_lohdjiboua",
                name = "Région du Lôh-Djiboua (Divo)",
                district = "District du Gôh-Djiboua",
                chefLieu = "Divo",
                description = "Pays Dida célèbre pour le tissu de raphia Attié, les plantations de cacao et le lac Lôh.",
                populationApprox = "1 100 000 hab.",
                surfaceArea = "10 650 km²",
                townsAndVillages = listOf("Divo", "Lakota", "Guitry"),
                communes = listOf("Divo", "Lakota", "Guitry"),
                villagesAndQuartiers = listOf("Hire", "Zikisso", "Dassioko"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_loh1", "Tisseurs de Pagne Rafia (Pagne Dida) à Lakota", "Sites Touristiques", "Savoir-faire artisanal unique du tissu végétal d'écorce de raphia.", "Lakota", "5.8520, -5.6810", 4.9)
                )
            ),

            // 25. Marahoué (Bouaflé)
            RegionInfo(
                id = "reg_marahoue",
                name = "Région de la Marahoué (Bouaflé)",
                district = "District Sassandra-Marahoué",
                chefLieu = "Bouaflé",
                description = "Région du Zaouli, la fameuse danse traditionnelle masquée classée au patrimoine immatériel de l'UNESCO.",
                populationApprox = "860 000 hab.",
                surfaceArea = "8 500 km²",
                townsAndVillages = listOf("Bouaflé", "Sinfra", "Zuénoula"),
                communes = listOf("Bouaflé", "Sinfra", "Zuénoula", "Bonon", "Gohitafla"),
                villagesAndQuartiers = listOf("Manfla", "Kouétinfla", "Tibéita"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_mar1", "Danse Masquée Zaouli de Manfla (UNESCO)", "Sites Touristiques", "La danse masquée la plus spectaculaire et rapide de Côte d'Ivoire.", "Manfla / Bouaflé", "6.9810, -5.7480", 5.0)
                )
            ),

            // 26. Mé (Adzopé)
            RegionInfo(
                id = "reg_me",
                name = "Région de la Mé (Adzopé)",
                district = "District des Lagunes",
                chefLieu = "Adzopé",
                description = "Pays Attié réputé pour sa musique Ahougnansou, son bois noble et son cacao.",
                populationApprox = "720 000 hab.",
                surfaceArea = "8 230 km²",
                townsAndVillages = listOf("Adzopé", "Akoupé", "Yakassé-Attobrou", "Alépé"),
                communes = listOf("Adzopé", "Akoupé", "Yakassé-Attobrou", "Alépé"),
                villagesAndQuartiers = listOf("Affery", "Becedi-Brignan", "Méagui"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_me1", "Forêt Classée de la Mabi-Yaya", "Sites Touristiques", "Réserve naturelle préservée de forêt tropicale humide.", "Adzopé Est", "6.1210, -3.8500", 4.7)
                )
            ),

            // 27. Moronou (Bongouanou)
            RegionInfo(
                id = "reg_moronou",
                name = "Région du Moronou (Bongouanou)",
                district = "District des Lacs",
                chefLieu = "Bongouanou",
                description = "Fief de l'ethnie Agni Morofoué, terre pionnière de la culture du café en Côte d'Ivoire.",
                populationApprox = "350 000 hab.",
                surfaceArea = "6 670 km²",
                townsAndVillages = listOf("Bongouanou", "Arrah", "M'Batto"),
                communes = listOf("Bongouanou", "Arrah", "M'Batto"),
                villagesAndQuartiers = listOf("Kotobi", "Anoumaba", "N'Douci"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_mor1", "Festival des Arts et Traditions Agni (FESTAGNI)", "Sites Touristiques", "Célébration annuelle de la royauté Morofoué.", "Bongouanou Centre", "6.6510, -4.0210", 4.8)
                )
            ),

            // 28. N'Zi (Dimbokro)
            RegionInfo(
                id = "reg_nzi",
                name = "Région du N'Zi (Dimbokro)",
                district = "District des Lacs",
                chefLieu = "Dimbokro",
                description = "Bassin historique du chemin de fer Abidjan-Niger et du fleuve N'Zi.",
                populationApprox = "250 000 hab.",
                surfaceArea = "4 820 km²",
                townsAndVillages = listOf("Dimbokro", "Bocanda", "Kouassi-Kouassikro"),
                communes = listOf("Dimbokro", "Bocanda", "Kouassi-Kouassikro"),
                villagesAndQuartiers = listOf("Abangourou", "Bengassou", "Djangokro"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_nzi1", "Viaduc Ferroviaire Historique du Fleuve N'Zi", "Sites Touristiques", "Ouvrage d'art spectaculaire construit au début du XXe siècle.", "Dimbokro Est", "6.6480, -4.7020", 4.8)
                )
            ),

            // 29. Nawa (Soubré)
            RegionInfo(
                id = "reg_nawa",
                name = "Région de la Nawa (Soubré)",
                district = "District du Bas-Sassandra",
                chefLieu = "Soubré",
                description = "1ère région productrice de cacao de Côte d'Ivoire, abritant les célèbres Chutes de la Nawa.",
                populationApprox = "1 050 000 hab.",
                surfaceArea = "9 100 km²",
                townsAndVillages = listOf("Soubré", "Méagui", "Buyo", "Guyo"),
                communes = listOf("Soubré", "Méagui", "Buyo", "Guyo"),
                villagesAndQuartiers = listOf("Grand-Zattry", "Yabayo", "Oureyo"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_naw1", "Les Chutes Sacrées de la Nawa", "Sites Touristiques", "Cascades impressionnantes sur le fleuve Sassandra, lieu de pèlerinage.", "Soubré 3km", "5.7810, -6.6020", 4.9),
                    PointOfInterest("poi_naw2", "Barrage Hydroélectrique de Soubré", "Administrations", "Le plus grand barrage hydroélectrique de Côte d'Ivoire.", "Soubré", "5.8120, -6.6210", 4.9)
                )
            ),

            // 30. Tchologo (Ferkessédougou)
            RegionInfo(
                id = "reg_tchologo",
                name = "Région du Tchologo (Ferké)",
                district = "District des Savanes",
                chefLieu = "Ferkessédougou",
                description = "Région sucrière et cotonnière, abritant la cité historique royale de Kong.",
                populationApprox = "460 000 hab.",
                surfaceArea = "17 728 km²",
                townsAndVillages = listOf("Ferkessédougou", "Ouangolodougou", "Kong"),
                communes = listOf("Ferkessédougou", "Ouangolodougou", "Kong"),
                villagesAndQuartiers = listOf("Togoniéré", "Koumbala", "Diawala"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_tch1", "Grande Mosquée Historique de Kong (UNESCO)", "Sites Touristiques", "Joyau de l'architecture de banco soudanaise du XVIIe siècle.", "Kong Centre", "9.1510, -4.6120", 5.0)
                )
            ),

            // 31. Worodougou (Séguéla)
            RegionInfo(
                id = "reg_worodougou",
                name = "Région du Worodougou (Séguéla)",
                district = "District du Woroba",
                chefLieu = "Séguéla",
                description = "Capitale du diamant brut de Côte d'Ivoire et de la danse guerrière M'Gbona.",
                populationApprox = "340 000 hab.",
                surfaceArea = "21 900 km²",
                townsAndVillages = listOf("Séguéla", "Kani"),
                communes = listOf("Séguéla", "Kani"),
                villagesAndQuartiers = listOf("Worofla", "Massala", "Dualla"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_wor1", "Mines de Diamants de Bobi-Diabra & Séguéla", "Sites Touristiques", "Sites diamantifères historiques du Worodougou.", "Séguéla Ouest", "7.9580, -6.6710", 4.8)
                )
            ),

            // 32. Hambol (Katiola)
            RegionInfo(
                id = "reg_hambol",
                name = "Région du Hambol (Katiola)",
                district = "District de la Vallée du Bandama",
                chefLieu = "Katiola",
                description = "Capitale de la poterie artisanale féminine Mangoro et du cajou.",
                populationApprox = "430 000 hab.",
                surfaceArea = "19 125 km²",
                townsAndVillages = listOf("Katiola", "Dabakala", "Niakaramandougou"),
                communes = listOf("Katiola", "Dabakala", "Niakaramandougou"),
                villagesAndQuartiers = listOf("Fronan", "Tafiré", "Arikokaha"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_ham1", "Village des Potières Mangoro de Katiola", "Sites Touristiques", "Artisanat d'art de poterie façonnée à la main par les femmes.", "Katiola Nord", "8.1380, -5.1020", 4.9)
                )
            ),

            // 33. Gôh (Gagnoa)
            RegionInfo(
                id = "reg_goh",
                name = "Région du Gôh (Gagnoa)",
                district = "District du Gôh-Djiboua",
                chefLieu = "Gagnoa",
                description = "Capitale du pays Bété réputée pour sa culture musicale, ses artistes et le cacao.",
                populationApprox = "870 000 hab.",
                surfaceArea = "7 327 km²",
                townsAndVillages = listOf("Gagnoa", "Oumé"),
                communes = listOf("Gagnoa", "Oumé", "Ouragahio", "Guibéroua"),
                villagesAndQuartiers = listOf("Mama", "Gnagbodougnoa", "Dignago", "Bayota"),
                pointsOfInterest = listOf(
                    PointOfInterest("poi_goh1", "Village de Mama & Musée de la Culture Bété", "Sites Touristiques", "Patrimoine coutumier et histoire contemporaine du pays Bété.", "Ouragahio / Mama", "6.2410, -5.9510", 4.8)
                )
            )
        )
    }
}
