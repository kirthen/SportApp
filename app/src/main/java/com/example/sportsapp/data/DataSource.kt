package com.example.sportsapp.data
// le data source = données fixes
object DataSource {

    val categories: List<Categorie> = listOf(
        Categorie(
            id = 1,
            nom = "Sports d'équipe",
            emoji = "👥",
            sports = listOf(
                Sport(
                    id = 1,
                    nom = "Football",
                    emoji = "⚽",
                    participants = "11 par équipe",
                    description = "Deux équipes s'affrontent pour marquer des buts en jouant avec les pieds. Seul le gardien a le droit d'utiliser ses mains dans sa surface."
                ),
                Sport(
                    id = 2,
                    nom = "Basketball",
                    emoji = "🏀",
                    participants = "5 par équipe",
                    description = "Deux équipes essaient de lancer le ballon dans un panier placé en hauteur. On avance en dribblant ou en faisant des passes."
                ),
                Sport(
                    id = 3,
                    nom = "Hockey sur glace",
                    emoji = "🏒",
                    participants = "6 par équipe",
                    description = "Les joueurs patinent et se disputent une rondelle avec un bâton pour la glisser dans le filet adverse."
                ),
                Sport(
                    id = 10,
                    nom = "Volleyball",
                    emoji = "🏐", participants = "6 par équipe",
                    description = "Deux équipes séparées par un filet envoient le ballon dans le terrain adverse avec les mains, sans le laisser toucher le sol."
                ),
                Sport(id = 11,
                    nom = "Baseball",
                    emoji = "⚾", participants = "9 par équipe",
                    description = "Une équipe lance et attrape la balle pendant que l'autre la frappe avec un bâton, puis court autour de quatre bases pour marquer des points."
                ),
                Sport(id = 12, nom = "Rugby",
                    emoji = "🏉",
                    participants = "15 par équipe",
                    description = "Deux équipes portent un ballon ovale et essaient de le déposer dans la zone adverse. On ne peut passer le ballon que vers l'arrière."
                )
            )
        ),
        Categorie(
            id = 2,
            nom = "Sports individuels",
            emoji = "🏃",
            sports = listOf(
                Sport(
                    id = 4,
                    nom = "Natation",
                    emoji = "🏊",
                    participants = "Individuel",
                    description = "Une course dans l'eau avec quatre nages : le crawl, le dos, la brasse et le papillon."
                ),
                Sport(
                    id = 5,
                    nom = "Tennis",
                    emoji = "🎾",
                    participants = "1 ou 2 par côté",
                    description = "Deux joueurs (ou deux paires) s'envoient une balle avec une raquette, par-dessus un filet."
                ),
                Sport(
                    id = 6,
                    nom = "Course à pied",
                    emoji = "🏃",
                    participants = "Individuel",
                    description = "Parcourir une distance le plus vite possible, du sprint de 100 mètres jusqu'au marathon de 42,195 km."
                ),
                Sport(id = 13, nom = "Gymnastique", emoji = "🤸", participants = "Individuel",
                    description = "Enchaîner des mouvements d'équilibre, de force et de souplesse, au sol et sur des appareils comme les barres ou la poutre."),
                Sport(id = 14, nom = "Cyclisme", emoji = "🚴", participants = "Individuel",
                    description = "Rouler sur un vélo le plus vite possible, sur route, sur piste ou en montagne."),
                Sport(id = 15, nom = "Golf", emoji = "⛳", participants = "Individuel",
                    description = "Frapper une petite balle avec des bâtons pour la mettre dans 18 trous en un minimum de coups.")
            )
        ),
        Categorie(
            id = 3,
            nom = "Sports d'hiver",
            emoji = "❄️",
            sports = listOf(
                Sport(
                    id = 7,
                    nom = "Ski alpin",
                    emoji = "⛷️",
                    participants = "Individuel",
                    description = "Descendre une pente enneigée le plus rapidement possible en passant entre des portes."
                ),
                Sport(
                    id = 8,
                    nom = "Patinage artistique",
                    emoji = "⛸️",
                    participants = "Individuel ou en couple",
                    description = "Enchaîner des sauts, des pirouettes et des pas sur la glace, en musique."
                ),
                Sport(
                    id = 9,
                    nom = "Planche à neige",
                    emoji = "🏂",
                    participants = "Individuel",
                    description = "Glisser sur la neige debout sur une seule planche, avec les deux pieds attachés dessus."
                ),
                Sport(id = 16, nom = "Curling", emoji = "🥌", participants = "4 par équipe",
                    description = "Deux équipes font glisser des pierres de granit sur la glace pour les arrêter le plus près possible d'une cible."),
                Sport(id = 17, nom = "Ski de fond", emoji = "🎿", participants = "Individuel",
                    description = "Avancer sur la neige avec des skis étroits, en poussant avec les bras et les jambes, sur de longues distances."),
                Sport(id = 18, nom = "Luge", emoji = "🛷", participants = "Individuel ou en double",
                    description = "Glisser couché sur le dos, les pieds devant, sur un petit traîneau dans un couloir de glace, à grande vitesse.")
            )
        )
    )
}
