package com.example.data.content

import androidx.compose.ui.graphics.Color
import com.example.data.model.CourseData
import com.example.data.model.CourseKind
import com.example.data.model.Exercise
import com.example.data.model.ExerciseType
import com.example.data.model.GuidePhrase
import com.example.data.model.MatchPair
import com.example.data.model.PathNodeData
import com.example.data.model.PathNodeType
import com.example.data.model.PenguinMood
import com.example.data.model.SectionData
import com.example.data.model.UnitData
import java.util.Locale

object LanguageCoursesContent {
    private val es = Locale("es", "ES")
    private val fr = Locale.FRENCH

    val spanishCourse = CourseData(
        id = "spanish",
        name = "Spanish",
        nativeSubtitle = "Español • Travel & Conversation",
        kind = CourseKind.LANGUAGE,
        flagCode = "ES",
        locale = es,
        accentColor = Color(0xFFFFC800),
        offlineSizeMb = 14,
        sections = listOf(
            SectionData(
                index = 0,
                title = "Section 1",
                scoreRangeLabel = "1 to 10",
                sampleTarget = "¡Hola! Un café, por favor.",
                sampleReading = "OH-lah! oon kah-FEH por fah-BOR",
                sampleMeaning = "Hello! A coffee, please.",
                mood = PenguinMood.WAVE,
                units = listOf(
                    UnitData(
                        index = 0,
                        title = "Order at a café",
                        subtitle = "Section 1, Unit 1",
                        accentColor = Color(0xFF58CC02),
                        accentLipColor = Color(0xFF46A302),
                        guidePhrases = listOf(
                            GuidePhrase("Un café con leche, por favor.", "oon kah-FEH kon LEH-cheh", "A coffee with milk, please."),
                            GuidePhrase("¿Cuánto cuesta?", "KWAHN-toh KWEHS-tah", "How much does it cost?"),
                            GuidePhrase("Muchas gracias", "MOO-chahs GRAH-syahs", "Thank you very much")
                        ),
                        nodes = listOf(
                            PathNodeData(
                                0, "Café Essentials", PathNodeType.STAR,
                                listOf(
                                    Exercise("es_learn1", ExerciseType.LEARN_CARD, "LEARN FIRST • SPANISH", "Coffee and Water", "café / agua", "kah-FEH / AH-gwah", speakText = "café y agua", speakLocale = es, correctAnswer = "Coffee / Water", hint = "Un café = a coffee. Agua = water. Por favor = please."),
                                    Exercise("es_learn1b", ExerciseType.LEARN_CARD, "LEARN FIRST • SPANISH", "Hello, Goodbye & Good morning", "hola / adiós / Buenos días", "OH-lah / ah-DYOHS / BWEH-nohs DEE-ahs", speakText = "hola, Buenos días, adiós", speakLocale = es, correctAnswer = "Hello / Goodbye / Good morning", hint = "Use Buenos días in the morning and adiós when leaving."),
                                    Exercise("es_learn1c", ExerciseType.LEARN_CARD, "LEARN FIRST • SPANISH", "Bread and Thank you", "pan / gracias", "pahn / GRAH-syahs", speakText = "pan, gracias", speakLocale = es, correctAnswer = "Bread / Thank you", hint = "pan = bread. gracias = thank you."),
                                    Exercise("es_1", ExerciseType.MULTIPLE_CHOICE, "QUICK CHECK", "How do you say \"coffee\"?", "coffee", speakText = "café", speakLocale = es, options = listOf("café", "agua", "pan", "té"), correctAnswer = "café"),
                                    Exercise("es_2", ExerciseType.WORD_BANK, "TRANSLATE THIS", "Translate to English", "Un café y agua, por favor.", "oon kah-FEH ee AH-gwah, por fah-BOR", speakText = "Un café y agua, por favor", speakLocale = es, wordBankWords = listOf("A", "coffee", "and", "water,", "please.", "milk", "bread"), correctWordSequence = listOf("A", "coffee", "and", "water,", "please.")),
                                    Exercise("es_3", ExerciseType.LISTENING, "LISTEN & SELECT", "Tap what you hear", "Buenos días", "BWEH-nohs DEE-ahs", speakText = "Buenos días", speakLocale = es, options = listOf("Good morning", "Good night", "Excuse me", "Goodbye"), correctAnswer = "Good morning"),
                                    Exercise("es_4", ExerciseType.MATCH_PAIRS, "MATCH PAIRS", "Match the Spanish pairs", speakLocale = es, pairs = listOf(
                                        MatchPair("hola", "hello", "hola"),
                                        MatchPair("agua", "water", "agua"),
                                        MatchPair("pan", "bread", "pan"),
                                        MatchPair("gracias", "thank you", "gracias"),
                                        MatchPair("adiós", "goodbye", "adiós")
                                    ))
                                ), xpReward = 15
                            ),
                            PathNodeData(
                                1, "Say Hello", PathNodeType.AUDIO,
                                listOf(
                                    Exercise("es_learn2", ExerciseType.LEARN_CARD, "LEARN FIRST • SPANISH", "Say hello & thanks!", "gracias", "GRAH-syahs", speakText = "gracias", speakLocale = es, correctAnswer = "Thank you", hint = "Hola = hello, ¿cómo estás? = how are you?, gracias = thank you!"),
                                    Exercise("es_5", ExerciseType.WORD_BANK, "BUILD IN SPANISH", "Say \"Hello, how are you?\"", "Hello, how are you?", speakText = "Hola, cómo estás", speakLocale = es, wordBankWords = listOf("Hola,", "¿cómo", "estás?", "gracias", "agua"), correctWordSequence = listOf("Hola,", "¿cómo", "estás?")),
                                    Exercise("es_6", ExerciseType.MULTIPLE_CHOICE, "QUICK CHECK", "What does \"gracias\" mean?", "gracias", speakText = "gracias", speakLocale = es, options = listOf("Thank you", "Please", "Sorry", "Hello"), correctAnswer = "Thank you")
                                ), xpReward = 15
                            ),
                            PathNodeData(2, "Treasure Chest", PathNodeType.CHEST, emptyList(), rewardGems = 40, xpReward = 10),
                            PathNodeData(
                                3, "Unit 1 Trophy", PathNodeType.TROPHY,
                                listOf(
                                    Exercise("es_learn3", ExerciseType.LEARN_CARD, "LEARN FIRST • SPANISH", "Quick refresher", "pan", "pahn", speakText = "pan", speakLocale = es, correctAnswer = "Bread", hint = "pan = bread! Muchas gracias = thank you very much."),
                                    Exercise("es_7", ExerciseType.MULTIPLE_CHOICE, "REVIEW", "How do you say \"bread\"?", "bread", speakText = "pan", speakLocale = es, options = listOf("pan", "té", "hola", "uno"), correctAnswer = "pan"),
                                    Exercise("es_8", ExerciseType.LISTENING, "REVIEW", "Tap what you hear", "Muchas gracias", speakText = "Muchas gracias", speakLocale = es, options = listOf("Thank you very much", "See you soon", "Good morning", "One coffee"), correctAnswer = "Thank you very much")
                                ), xpReward = 25
                            )
                        )
                    )
                )
            )
        )
    )

    val frenchCourse = CourseData(
        id = "french",
        name = "French",
        nativeSubtitle = "Français • Bakery & Everyday",
        kind = CourseKind.LANGUAGE,
        flagCode = "FR",
        locale = fr,
        accentColor = Color(0xFF1CB0F6),
        offlineSizeMb = 14,
        sections = listOf(
            SectionData(
                index = 0,
                title = "Section 1",
                scoreRangeLabel = "1 to 10",
                sampleTarget = "Bonjour ! Un croissant, s'il vous plaît.",
                sampleReading = "bon-ZHOOR! uhn krwah-SAHN seel voo PLEH",
                sampleMeaning = "Hello! A croissant, please.",
                mood = PenguinMood.COOL,
                units = listOf(
                    UnitData(
                        index = 0,
                        title = "Visit a bakery",
                        subtitle = "Section 1, Unit 1",
                        accentColor = Color(0xFF1CB0F6),
                        accentLipColor = Color(0xFF1899D6),
                        guidePhrases = listOf(
                            GuidePhrase("Bonjour !", "bon-ZHOOR", "Hello / Good day"),
                            GuidePhrase("Un croissant, s'il vous plaît.", "uhn krwah-SAHN seel voo PLEH", "A croissant, please."),
                            GuidePhrase("Merci beaucoup", "mehr-SEE boh-KOO", "Thank you very much")
                        ),
                        nodes = listOf(
                            PathNodeData(
                                0, "Bonjour!", PathNodeType.STAR,
                                listOf(
                                    Exercise("fr_learn1", ExerciseType.LEARN_CARD, "LEARN FIRST • FRENCH", "Hello & Thank you", "bonjour / merci", "bon-ZHOOR / mehr-SEE", speakText = "bonjour, merci", speakLocale = fr, correctAnswer = "Hello / Thank you", hint = "bonjour = hello. merci = thank you."),
                                    Exercise("fr_learn1b", ExerciseType.LEARN_CARD, "LEARN FIRST • FRENCH", "Bread, Water & Cat", "pain / eau / chat", "pahn / oh / shah", speakText = "pain, eau, chat", speakLocale = fr, correctAnswer = "Bread / Water / Cat", hint = "pain = bread, eau = water (pronounced 'oh'), chat = cat."),
                                    Exercise("fr_learn1c", ExerciseType.LEARN_CARD, "LEARN FIRST • FRENCH", "At the bakery", "un café et un croissant", "uhn kah-FEH eh uhn krwah-SAHN", speakText = "un café et un croissant", speakLocale = fr, correctAnswer = "A coffee and a croissant", hint = "et means 'and' in French."),
                                    Exercise("fr_1", ExerciseType.MULTIPLE_CHOICE, "QUICK CHECK", "How do you say \"thank you\"?", "thank you", speakText = "merci", speakLocale = fr, options = listOf("merci", "bonjour", "pain", "chat"), correctAnswer = "merci"),
                                    Exercise("fr_2", ExerciseType.WORD_BANK, "TRANSLATE THIS", "Translate into English", "Un café et un croissant", "uhn kah-FEH eh uhn krwah-SAHN", speakText = "Un café et un croissant", speakLocale = fr, wordBankWords = listOf("A", "coffee", "and", "a", "croissant", "tea", "cat"), correctWordSequence = listOf("A", "coffee", "and", "a", "croissant")),
                                    Exercise("fr_3", ExerciseType.MATCH_PAIRS, "MATCH PAIRS", "Match French words", speakLocale = fr, pairs = listOf(
                                        MatchPair("bonjour", "hello", "bonjour"),
                                        MatchPair("merci", "thank you", "merci"),
                                        MatchPair("pain", "bread", "pain"),
                                        MatchPair("eau", "water", "eau"),
                                        MatchPair("chat", "cat", "chat")
                                    ))
                                ), xpReward = 15
                            ),
                            PathNodeData(
                                1, "At the Café", PathNodeType.BOOK,
                                listOf(
                                    Exercise("fr_learn2", ExerciseType.LEARN_CARD, "LEARN FIRST • FRENCH", "Yes & Please", "oui / s'il vous plaît", "wee / seel voo PLEH", speakText = "oui, s'il vous plaît", speakLocale = fr, correctAnswer = "Yes / Please", hint = "oui = yes (pronounced 'wee'!). s'il vous plaît = please."),
                                    Exercise("fr_4", ExerciseType.LISTENING, "LISTEN & SELECT", "Tap what you hear", "S'il vous plaît", speakText = "S'il vous plaît", speakLocale = fr, options = listOf("Please", "Good night", "Yes", "Goodbye"), correctAnswer = "Please"),
                                    Exercise("fr_5", ExerciseType.MULTIPLE_CHOICE, "QUICK CHECK", "What does \"oui\" mean?", "oui", speakText = "oui", speakLocale = fr, options = listOf("Yes", "No", "Maybe", "Water"), correctAnswer = "Yes")
                                ), xpReward = 15
                            ),
                            PathNodeData(2, "Treasure Chest", PathNodeType.CHEST, emptyList(), rewardGems = 40, xpReward = 10)
                        )
                    )
                )
            )
        )
    )
}
