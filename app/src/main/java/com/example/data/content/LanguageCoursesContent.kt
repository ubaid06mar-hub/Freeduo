package com.example.data.content

import androidx.compose.ui.graphics.Color
import com.example.data.model.CourseData

object LanguageCoursesContent {
    private val spanishVocab = listOf(
        // Section 1: Greetings & Basics
        VocabItem("Hola", "OH-lah", "Hello"),
        VocabItem("Buenos días", "BWEH-nohs DEE-ahs", "Good morning"),
        VocabItem("Buenas noches", "BWEH-nahs NOH-chehs", "Good night"),
        VocabItem("Adiós", "ah-DYOHS", "Goodbye"),
        VocabItem("Gracias", "GRAH-syahs", "Thank you"),
        VocabItem("Por favor", "por fah-BOR", "Please"),
        VocabItem("Lo siento", "loh SYEHN-toh", "I'm sorry"),
        VocabItem("De nada", "deh NAH-dah", "You're welcome"),

        // Section 2: Food & Drink
        VocabItem("Agua", "AH-gwah", "Water"),
        VocabItem("Café", "kah-FEH", "Coffee"),
        VocabItem("Leche", "LEH-cheh", "Milk"),
        VocabItem("Pan", "pahn", "Bread"),
        VocabItem("Queso", "KEH-soh", "Cheese"),
        VocabItem("Manzana", "mahn-SAH-nah", "Apple"),
        VocabItem("Té", "teh", "Tea"),
        VocabItem("Comida", "koh-MEE-dah", "Food / meal"),

        // Section 3: Places & Travel
        VocabItem("Aeropuerto", "ah-eh-roh-PWEHR-toh", "Airport"),
        VocabItem("Estación", "ehs-tah-SYOHN", "Station"),
        VocabItem("Hotel", "oh-TEHL", "Hotel"),
        VocabItem("Calle", "KAH-yeh", "Street"),
        VocabItem("Derecha", "deh-REH-chah", "Right"),
        VocabItem("Izquierda", "ees-KYEHR-dah", "Left"),
        VocabItem("Playa", "PLAH-yah", "Beach"),
        VocabItem("Ciudad", "syoo-DAHD", "City"),

        // Section 4: People & Life
        VocabItem("Familia", "fah-MEE-lyah", "Family"),
        VocabItem("Amigo", "ah-MEE-goh", "Friend"),
        VocabItem("Madre", "MAH-dreh", "Mother"),
        VocabItem("Padre", "PAH-dreh", "Father"),
        VocabItem("Hermano", "ehr-MAH-noh", "Brother"),
        VocabItem("Profesor", "proh-feh-SOHR", "Teacher"),
        VocabItem("Perro", "PEH-rroh", "Dog"),
        VocabItem("Gato", "GAH-toh", "Cat"),

        // Section 5: Numbers & Time
        VocabItem("Uno", "OO-noh", "One (1)"),
        VocabItem("Dos", "dohs", "Two (2)"),
        VocabItem("Tres", "trehs", "Three (3)"),
        VocabItem("Diez", "dyehs", "Ten (10)"),
        VocabItem("Hoy", "oy", "Today"),
        VocabItem("Mañana", "mah-NYAH-nah", "Tomorrow"),
        VocabItem("Ayer", "ah-YEHR", "Yesterday"),
        VocabItem("Hora", "OH-rah", "Hour / time"),

        // Section 6: Everyday Phrases
        VocabItem("¿Cómo estás?", "KOH-moh ehs-TAHS", "How are you?"),
        VocabItem("Estoy bien", "ehs-TOY byehn", "I am well"),
        VocabItem("¿Cuánto cuesta?", "KWAHN-toh KWEHS-tah", "How much is it?"),
        VocabItem("No entiendo", "noh ehn-TYEHN-doh", "I don't understand"),
        VocabItem("Más despacio", "mahs dehs-PAH-syoh", "More slowly"),
        VocabItem("Me gusta", "meh GOOS-tah", "I like it"),
        VocabItem("Buen viaje", "bwehn BYAH-heh", "Have a good trip"),
        VocabItem("Hasta pronto", "AHS-tah PROHN-toh", "See you soon")
    )

    private val frenchVocab = listOf(
        // Section 1: Greetings & Basics
        VocabItem("Bonjour", "bon-ZHOOR", "Hello / Good day"),
        VocabItem("Bonsoir", "bon-SWAHR", "Good evening"),
        VocabItem("Au revoir", "oh ruh-VWAHR", "Goodbye"),
        VocabItem("Merci", "mehr-SEE", "Thank you"),
        VocabItem("S'il vous plaît", "seel voo PLEH", "Please"),
        VocabItem("Pardon", "par-DOHN", "Excuse me"),
        VocabItem("Oui", "wee", "Yes"),
        VocabItem("Non", "nohn", "No"),

        // Section 2: Bakery & Café
        VocabItem("Café", "kah-FEH", "Coffee"),
        VocabItem("Croissant", "krwah-SAHN", "Croissant"),
        VocabItem("Pain", "pahn", "Bread"),
        VocabItem("Eau", "oh", "Water"),
        VocabItem("Lait", "leh", "Milk"),
        VocabItem("Fromage", "froh-MAHZH", "Cheese"),
        VocabItem("Pomme", "pohm", "Apple"),
        VocabItem("Thé", "teh", "Tea"),

        // Section 3: Paris & Travel
        VocabItem("Gare", "gar", "Train station"),
        VocabItem("Aéroport", "ah-eh-roh-POR", "Airport"),
        VocabItem("Métro", "meh-TROH", "Subway"),
        VocabItem("Hôtel", "oh-TEHL", "Hotel"),
        VocabItem("Rue", "roo", "Street"),
        VocabItem("Droite", "drwaht", "Right"),
        VocabItem("Gauche", "gohsh", "Left"),
        VocabItem("Musée", "moo-ZEH", "Museum"),

        // Section 4: People & Home
        VocabItem("Famille", "fah-MEE", "Family"),
        VocabItem("Ami", "ah-MEE", "Friend"),
        VocabItem("Mère", "mehr", "Mother"),
        VocabItem("Père", "pehr", "Father"),
        VocabItem("Maison", "meh-ZOHN", "House"),
        VocabItem("Livre", "LEE-vruh", "Book"),
        VocabItem("Chat", "shah", "Cat"),
        VocabItem("Chien", "shyehn", "Dog"),

        // Section 5: Numbers & Time
        VocabItem("Un", "uhn", "One (1)"),
        VocabItem("Deux", "duh", "Two (2)"),
        VocabItem("Trois", "trwah", "Three (3)"),
        VocabItem("Dix", "dees", "Ten (10)"),
        VocabItem("Aujourd'hui", "oh-zhoor-DWEE", "Today"),
        VocabItem("Demain", "duh-MAHN", "Tomorrow"),
        VocabItem("Matin", "mah-TAHN", "Morning"),
        VocabItem("Nuit", "nwee", "Night"),

        // Section 6: Everyday Phrases
        VocabItem("Comment ça va?", "koh-mahn sah VAH", "How are you?"),
        VocabItem("Très bien", "treh byehn", "Very well"),
        VocabItem("Combien?", "kohm-BYEHN", "How much?"),
        VocabItem("J'aime ça", "zhem sah", "I like this"),
        VocabItem("Je ne sais pas", "zhuh nuh seh PAH", "I don't know"),
        VocabItem("À bientôt", "ah byehn-TOH", "See you soon"),
        VocabItem("Bon appétit", "bon ah-peh-TEE", "Enjoy your meal"),
        VocabItem("Félicitations", "feh-lee-see-tah-SYOHN", "Congratulations")
    )

    val spanishCourse: CourseData = CourseGenerator.buildLanguageCourse(
        LanguageCourseSpec(
            id = "spanish",
            name = "Spanish",
            nativeSubtitle = "Español • 48 Words & Phrases",
            flagCode = "ES",
            localeTag = "es-ES",
            accentColor = Color(0xFFFFC928),
            region = "Popular",
            vocab = spanishVocab,
            offlineSizeMb = 14
        )
    )

    val frenchCourse: CourseData = CourseGenerator.buildLanguageCourse(
        LanguageCourseSpec(
            id = "french",
            name = "French",
            nativeSubtitle = "Français • 48 Words & Phrases",
            flagCode = "FR",
            localeTag = "fr-FR",
            accentColor = Color(0xFF25B4F7),
            region = "Popular",
            vocab = frenchVocab,
            offlineSizeMb = 14
        )
    )
}
