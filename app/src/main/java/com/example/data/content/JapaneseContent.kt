package com.example.data.content

import androidx.compose.ui.graphics.Color
import com.example.data.model.CharacterItem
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

object JapaneseContent {
    private val jp = Locale.JAPANESE

    val hiragana: List<CharacterItem> = listOf(
        CharacterItem("hiragana", "あ", "a", "ah", "Vowels", "Start with horizontal bar, then curved vertical, then loop."),
        CharacterItem("hiragana", "い", "i", "ee", "Vowels", "Two gentle downward curves facing each other."),
        CharacterItem("hiragana", "う", "u", "oo", "Vowels", "Short top flick, then a wide crescent curve."),
        CharacterItem("hiragana", "え", "e", "eh", "Vowels", "Top dash, then a zigzag ribbon down to the right."),
        CharacterItem("hiragana", "お", "o", "oh", "Vowels", "Horizontal dash, vertical loop, finish with a small dot."),

        CharacterItem("hiragana", "か", "ka", "kah", "K-row", "Curved hook, diagonal slash, small side stroke."),
        CharacterItem("hiragana", "き", "ki", "kee", "K-row", "Two slanted dashes, diagonal stem, curved base."),
        CharacterItem("hiragana", "く", "ku", "koo", "K-row", "One clean angle pointing left, like a bird beak."),
        CharacterItem("hiragana", "け", "ke", "keh", "K-row", "Left curved bar, then cross + swooping vertical line."),
        CharacterItem("hiragana", "こ", "ko", "koh", "K-row", "Two parallel rounded bars, top flicks down."),

        CharacterItem("hiragana", "さ", "sa", "sah", "S-row", "Slanted bar, cross stroke, gentle curved bowl below."),
        CharacterItem("hiragana", "し", "shi", "shee", "S-row", "One smooth J-shaped fishhook curve."),
        CharacterItem("hiragana", "す", "su", "soo", "S-row", "Top bar, stem looping leftward, tail sweeps down."),
        CharacterItem("hiragana", "せ", "se", "seh", "S-row", "Horizontal bar, short right hook, tall left L-stroke."),
        CharacterItem("hiragana", "そ", "so", "soh", "S-row", "Continuous Z-like zigzag flowing into a C curve."),

        CharacterItem("hiragana", "た", "ta", "tah", "T-row", "Cross on left, then two short rounded lines on right."),
        CharacterItem("hiragana", "ち", "chi", "chee", "T-row", "Horizontal bar, stem curling into a playful number 5."),
        CharacterItem("hiragana", "つ", "tsu", "tsoo", "T-row", "One sweeping ocean-wave curve to the bottom left."),
        CharacterItem("hiragana", "て", "te", "teh", "T-row", "Start top-left, curve back around like a C."),
        CharacterItem("hiragana", "と", "to", "toh", "T-row", "Short angled tick joining a big rounded C."),

        CharacterItem("hiragana", "な", "na", "nah", "N-row", "Small cross, right tick, looping vertical knot below."),
        CharacterItem("hiragana", "に", "ni", "nee", "N-row", "Left vertical stroke, two parallel bars on right."),
        CharacterItem("hiragana", "ぬ", "nu", "noo", "N-row", "Crossing arcs finishing with a tiny curly loop."),
        CharacterItem("hiragana", "ね", "ne", "neh", "N-row", "Vertical pole, zigzag sweep, tidy little loop."),
        CharacterItem("hiragana", "の", "no", "noh", "N-row", "One swirling spiral like a cinnamon roll."),

        CharacterItem("hiragana", "は", "ha", "hah", "H-row", "Left pole, right bar looping down at the base."),
        CharacterItem("hiragana", "ひ", "hi", "hee", "H-row", "Smiling U-shape swinging up on both sides."),
        CharacterItem("hiragana", "ふ", "fu", "foo", "H-row", "Top dot, central soft hook, two flanking ticks."),
        CharacterItem("hiragana", "へ", "he", "heh", "H-row", "Simple little mountain peak."),
        CharacterItem("hiragana", "ほ", "ho", "hoh", "H-row", "Like は, with an extra horizontal roof bar."),

        CharacterItem("hiragana", "ま", "ma", "mah", "M-row", "Two parallel bars, vertical stem ending in a loop."),
        CharacterItem("hiragana", "み", "mi", "mee", "M-row", "Loopy number 2 crossed by a diagonal slash."),
        CharacterItem("hiragana", "む", "mu", "moo", "M-row", "Top bar, loopy tail swinging up, right accent dot."),
        CharacterItem("hiragana", "め", "me", "meh", "M-row", "Smooth pretzel curve without the extra tail loop."),
        CharacterItem("hiragana", "も", "mo", "moh", "M-row", "Curved hook crossed by two short bars."),

        CharacterItem("hiragana", "や", "ya", "yah", "Y-row", "Wide rounded arc, tiny side tick, diagonal pole."),
        CharacterItem("hiragana", "ゆ", "yu", "yoo", "Y-row", "Looks like a tropical fish swimming left."),
        CharacterItem("hiragana", "よ", "yo", "yoh", "Y-row", "Short shelf bar, vertical stem curling left."),

        CharacterItem("hiragana", "ら", "ra", "rah", "R-row", "Top dash and a rounded 5 shape."),
        CharacterItem("hiragana", "り", "ri", "ree", "R-row", "Two vertical flowing curves, right one longer."),
        CharacterItem("hiragana", "る", "ru", "roo", "R-row", "Number 3 ending in a tiny curled loop."),
        CharacterItem("hiragana", "れ", "re", "reh", "R-row", "Left pole with a rising right swoosh."),
        CharacterItem("hiragana", "ろ", "ro", "roh", "R-row", "Like る, clean number 3 without a loop."),

        CharacterItem("hiragana", "わ", "wa", "wah", "W-row", "Left pole and a wide rounded umbrella curve."),
        CharacterItem("hiragana", "を", "wo", "woh", "W-row", "Object particle — sounds like 'o'."),
        CharacterItem("hiragana", "ん", "n", "n", "N-end", "Single cursive 'h' wave finishing upward.")
    )

    val katakana: List<CharacterItem> = listOf(
        CharacterItem("katakana", "ア", "a", "ah", "Vowels"),
        CharacterItem("katakana", "イ", "i", "ee", "Vowels"),
        CharacterItem("katakana", "ウ", "u", "oo", "Vowels"),
        CharacterItem("katakana", "エ", "e", "eh", "Vowels"),
        CharacterItem("katakana", "オ", "o", "oh", "Vowels"),

        CharacterItem("katakana", "カ", "ka", "kah", "K-row"),
        CharacterItem("katakana", "キ", "ki", "kee", "K-row"),
        CharacterItem("katakana", "ク", "ku", "koo", "K-row"),
        CharacterItem("katakana", "ケ", "ke", "keh", "K-row"),
        CharacterItem("katakana", "コ", "ko", "koh", "K-row"),

        CharacterItem("katakana", "サ", "sa", "sah", "S-row"),
        CharacterItem("katakana", "シ", "shi", "shee", "S-row"),
        CharacterItem("katakana", "ス", "su", "soo", "S-row"),
        CharacterItem("katakana", "セ", "se", "seh", "S-row"),
        CharacterItem("katakana", "ソ", "so", "soh", "S-row"),

        CharacterItem("katakana", "タ", "ta", "tah", "T-row"),
        CharacterItem("katakana", "チ", "chi", "chee", "T-row"),
        CharacterItem("katakana", "ツ", "tsu", "tsoo", "T-row"),
        CharacterItem("katakana", "テ", "te", "teh", "T-row"),
        CharacterItem("katakana", "ト", "to", "toh", "T-row"),

        CharacterItem("katakana", "ナ", "na", "nah", "N-row"),
        CharacterItem("katakana", "ニ", "ni", "nee", "N-row"),
        CharacterItem("katakana", "ヌ", "nu", "noo", "N-row"),
        CharacterItem("katakana", "ネ", "ne", "neh", "N-row"),
        CharacterItem("katakana", "ノ", "no", "noh", "N-row"),

        CharacterItem("katakana", "ハ", "ha", "hah", "H-row"),
        CharacterItem("katakana", "ヒ", "hi", "hee", "H-row"),
        CharacterItem("katakana", "フ", "fu", "foo", "H-row"),
        CharacterItem("katakana", "ヘ", "he", "heh", "H-row"),
        CharacterItem("katakana", "ホ", "ho", "hoh", "H-row"),

        CharacterItem("katakana", "マ", "ma", "mah", "M-row"),
        CharacterItem("katakana", "ミ", "mi", "mee", "M-row"),
        CharacterItem("katakana", "ム", "mu", "moo", "M-row"),
        CharacterItem("katakana", "メ", "me", "meh", "M-row"),
        CharacterItem("katakana", "モ", "mo", "moh", "M-row"),

        CharacterItem("katakana", "ヤ", "ya", "yah", "Y-row"),
        CharacterItem("katakana", "ユ", "yu", "yoo", "Y-row"),
        CharacterItem("katakana", "ヨ", "yo", "yoh", "Y-row"),

        CharacterItem("katakana", "ラ", "ra", "rah", "R-row"),
        CharacterItem("katakana", "リ", "ri", "ree", "R-row"),
        CharacterItem("katakana", "ル", "ru", "roo", "R-row"),
        CharacterItem("katakana", "レ", "re", "reh", "R-row"),
        CharacterItem("katakana", "ロ", "ro", "roh", "R-row"),

        CharacterItem("katakana", "ワ", "wa", "wah", "W-row"),
        CharacterItem("katakana", "ヲ", "wo", "woh", "W-row"),
        CharacterItem("katakana", "ン", "n", "n", "N-end")
    )

    val kanji: List<CharacterItem> = listOf(
        CharacterItem("kanji", "一", "ichi", "one", "Numbers", "Single horizontal line."),
        CharacterItem("kanji", "二", "ni", "two", "Numbers", "Two horizontal lines."),
        CharacterItem("kanji", "三", "san", "three", "Numbers", "Three stacked horizontal lines."),
        CharacterItem("kanji", "日", "nichi / hi", "sun / day", "Nature", "Looks like a bright window to the sun."),
        CharacterItem("kanji", "月", "getsu / tsuki", "moon / month", "Nature", "Crescent moon shape."),
        CharacterItem("kanji", "水", "mizu / sui", "water", "Nature", "Splashing river currents."),
        CharacterItem("kanji", "火", "hi / ka", "fire", "Nature", "Flickering flames."),
        CharacterItem("kanji", "木", "ki / moku", "tree", "Nature", "Trunk with branches and roots."),
        CharacterItem("kanji", "山", "yama / san", "mountain", "Nature", "Three mountain peaks."),
        CharacterItem("kanji", "川", "kawa", "river", "Nature", "Three flowing streams."),
        CharacterItem("kanji", "人", "hito / jin", "person", "People", "Two legs walking forward."),
        CharacterItem("kanji", "大", "dai / oo", "big", "Size", "Person stretching arms wide."),
        CharacterItem("kanji", "小", "shou / chii", "small", "Size", "Tiny split drop."),
        CharacterItem("kanji", "口", "kuchi", "mouth", "Body", "Square open mouth."),
        CharacterItem("kanji", "目", "me", "eye", "Body", "Sideways eye box."),
        CharacterItem("kanji", "茶", "cha", "tea", "Food", "Grass roof above a tree."),
        CharacterItem("kanji", "食", "ta / shoku", "eat", "Food", "Roof over a bowl of rice."),
        CharacterItem("kanji", "飲", "no / in", "drink", "Food", "Sharing a drink."),
        CharacterItem("kanji", "円", "en", "yen / circle", "Daily", "Currency of Japan."),
        CharacterItem("kanji", "学", "gaku / mana", "study", "Daily", "Child under a bright roof.")
    )

    private fun orderFoodExercises(): List<Exercise> = listOf(
        Exercise(
            id = "jp_u1_learn_mizu",
            type = ExerciseType.LEARN_CARD,
            tag = "LEARN FIRST • JAPANESE",
            prompt = "Meet a key word: Water",
            targetText = "みず",
            romaji = "mizu",
            speakText = "みず",
            speakLocale = jp,
            correctAnswer = "Water",
            hint = "みず (mizu) means water! Picture a misty blue river — mi-zu."
        ),
        Exercise(
            id = "jp_u1_learn_ocha",
            type = ExerciseType.LEARN_CARD,
            tag = "LEARN FIRST • JAPANESE",
            prompt = "Meet a key word: Green Tea",
            targetText = "おちゃ",
            romaji = "ocha",
            speakText = "おちゃ",
            speakLocale = jp,
            correctAnswer = "Green tea",
            hint = "おちゃ (ocha) means green tea! The 'o' makes it polite — sounds like 'oh-cha!'"
        ),
        Exercise(
            id = "jp_u1_learn_sushi",
            type = ExerciseType.LEARN_CARD,
            tag = "LEARN FIRST • JAPANESE",
            prompt = "Meet a food word: Sushi",
            targetText = "すし",
            romaji = "sushi",
            speakText = "すし",
            speakLocale = jp,
            correctAnswer = "Sushi",
            hint = "すし (sushi) means sushi! Add ください (kudasai) to say 'please'."
        ),
        Exercise(
            id = "jp_u1_learn_gohan",
            type = ExerciseType.LEARN_CARD,
            tag = "LEARN FIRST • JAPANESE",
            prompt = "Meet a food word: Rice",
            targetText = "ごはん",
            romaji = "gohan",
            speakText = "ごはん",
            speakLocale = jp,
            correctAnswer = "Rice / meal",
            hint = "ごはん (gohan) means cooked rice or a meal."
        ),
        Exercise(
            id = "jp_u1_learn_kudasai",
            type = ExerciseType.LEARN_CARD,
            tag = "LEARN FIRST • JAPANESE",
            prompt = "How to say 'please'",
            targetText = "ください",
            romaji = "kudasai",
            speakText = "ください",
            speakLocale = jp,
            correctAnswer = "Please",
            hint = "Add ください (kudasai) after any item to politely ask for it."
        ),
        Exercise(
            id = "jp_u1_e1",
            type = ExerciseType.MULTIPLE_CHOICE,
            tag = "QUICK CHECK",
            prompt = "Now you know it! Which one means \"green tea\"?",
            targetText = "green tea",
            speakText = "おちゃ",
            speakLocale = jp,
            options = listOf("おちゃ (ocha)", "みず (mizu)", "すし (sushi)", "ごはん (gohan)"),
            correctAnswer = "おちゃ (ocha)",
            hint = "Ocha means green tea in Japanese."
        ),
        Exercise(
            id = "jp_u1_e1b",
            type = ExerciseType.MULTIPLE_CHOICE,
            tag = "QUICK CHECK",
            prompt = "What does みず (mizu) mean?",
            targetText = "みず",
            romaji = "mizu",
            speakText = "みず",
            speakLocale = jp,
            options = listOf("Water", "Green tea", "Sushi", "Rice"),
            correctAnswer = "Water",
            hint = "Remember the first card! みず (mizu) = Water."
        ),
        Exercise(
            id = "jp_u1_e2",
            type = ExerciseType.WORD_BANK,
            tag = "TRANSLATE THIS",
            prompt = "Translate this sentence (と = and)",
            targetText = "みず と おちゃ、ください。",
            romaji = "mizu to ocha, kudasai.",
            speakText = "みずとおちゃ、ください",
            speakLocale = jp,
            wordBankWords = listOf("Water", "and", "green tea,", "please.", "sushi", "hello"),
            correctWordSequence = listOf("Water", "and", "green tea,", "please.")
        ),
        Exercise(
            id = "jp_u1_e3",
            type = ExerciseType.LISTENING,
            tag = "LISTEN & SELECT",
            prompt = "Tap what you hear",
            targetText = "すし と みず",
            romaji = "sushi to mizu",
            speakText = "すしとみず",
            speakLocale = jp,
            options = listOf("Sushi and water", "Green tea and rice", "Hello, please", "Excuse me"),
            correctAnswer = "Sushi and water"
        ),
        Exercise(
            id = "jp_u1_e4",
            type = ExerciseType.MATCH_PAIRS,
            tag = "MATCH PAIRS",
            prompt = "Tap the matching pairs",
            speakLocale = jp,
            pairs = listOf(
                MatchPair("みず", "water", "みず"),
                MatchPair("おちゃ", "green tea", "おちゃ"),
                MatchPair("すし", "sushi", "すし"),
                MatchPair("ごはん", "rice", "ごはん"),
                MatchPair("ください", "please", "ください")
            )
        ),
        Exercise(
            id = "jp_u1_e5",
            type = ExerciseType.WORD_BANK,
            tag = "BUILD IN JAPANESE",
            prompt = "How do you say \"Sushi, please\"?",
            targetText = "Sushi, please",
            speakText = "すし、ください",
            speakLocale = jp,
            wordBankWords = listOf("すし", "ください", "みず", "おちゃ", "ありがとう"),
            correctWordSequence = listOf("すし", "ください")
        )
    )

    private fun greetingsExercises(): List<Exercise> = listOf(
        Exercise(
            id = "jp_u2_learn1",
            type = ExerciseType.LEARN_CARD,
            tag = "LEARN FIRST • GREETINGS",
            prompt = "Say hello in Japanese!",
            targetText = "こんにちは",
            romaji = "konnichiwa",
            speakText = "こんにちは",
            speakLocale = jp,
            correctAnswer = "Hello / Good afternoon",
            hint = "こんにちは (konnichiwa) is the classic daytime greeting — friendly and polite!"
        ),
        Exercise(
            id = "jp_u2_learn2",
            type = ExerciseType.LEARN_CARD,
            tag = "LEARN FIRST • POLITE",
            prompt = "Say thank you in Japanese",
            targetText = "ありがとう",
            romaji = "arigatou",
            speakText = "ありがとう",
            speakLocale = jp,
            correctAnswer = "Thank you",
            hint = "ありがとう (arigatou) = Thank you."
        ),
        Exercise(
            id = "jp_u2_learn_ohayou",
            type = ExerciseType.LEARN_CARD,
            tag = "LEARN FIRST • POLITE",
            prompt = "Say good morning politely",
            targetText = "おはよう ございます",
            romaji = "ohayou gozaimasu",
            speakText = "おはようございます",
            speakLocale = jp,
            correctAnswer = "Good morning",
            hint = "おはようございます (ohayou gozaimasu) = Good morning!"
        ),
        Exercise(
            id = "jp_u2_learn_sumimasen",
            type = ExerciseType.LEARN_CARD,
            tag = "LEARN FIRST • POLITE",
            prompt = "Say excuse me / I'm sorry",
            targetText = "すみません",
            romaji = "sumimasen",
            speakText = "すみません",
            speakLocale = jp,
            correctAnswer = "Excuse me",
            hint = "すみません (sumimasen) politely gets someone's attention."
        ),
        Exercise(
            id = "jp_u2_learn_hai_iie",
            type = ExerciseType.LEARN_CARD,
            tag = "LEARN FIRST • BASICS",
            prompt = "Yes and No in Japanese",
            targetText = "はい / いいえ",
            romaji = "hai (yes) • iie (no)",
            speakText = "はい、いいえ",
            speakLocale = jp,
            correctAnswer = "Yes / No",
            hint = "はい (hai) = yes. いいえ (iie) = no."
        ),
        Exercise(
            id = "jp_u2_e1",
            type = ExerciseType.MULTIPLE_CHOICE,
            tag = "QUICK CHECK",
            prompt = "How do you say \"Hello\"?",
            targetText = "Hello",
            speakText = "こんにちは",
            speakLocale = jp,
            options = listOf("こんにちは (konnichiwa)", "さようなら (sayounara)", "みず (mizu)", "はい (hai)"),
            correctAnswer = "こんにちは (konnichiwa)"
        ),
        Exercise(
            id = "jp_u2_e2",
            type = ExerciseType.LISTENING,
            tag = "TAP WHAT YOU HEAR",
            prompt = "Listen closely",
            targetText = "ありがとう",
            romaji = "arigatou",
            speakText = "ありがとう",
            speakLocale = jp,
            options = listOf("Thank you", "Good night", "Excuse me", "Green tea"),
            correctAnswer = "Thank you"
        ),
        Exercise(
            id = "jp_u2_e3",
            type = ExerciseType.WORD_BANK,
            tag = "TRANSLATE THIS",
            prompt = "Translate into English",
            targetText = "おはよう ございます",
            romaji = "ohayou gozaimasu",
            speakText = "おはようございます",
            speakLocale = jp,
            wordBankWords = listOf("Good", "morning", "night", "please", "water"),
            correctWordSequence = listOf("Good", "morning")
        ),
        Exercise(
            id = "jp_u2_e4",
            type = ExerciseType.MATCH_PAIRS,
            tag = "MATCH PAIRS",
            prompt = "Match the polite phrases",
            speakLocale = jp,
            pairs = listOf(
                MatchPair("こんにちは", "hello", "こんにちは"),
                MatchPair("ありがとう", "thank you", "ありがとう"),
                MatchPair("すみません", "excuse me", "すみません"),
                MatchPair("はい", "yes", "はい"),
                MatchPair("いいえ", "no", "いいえ")
            )
        )
    )

    private fun travelExercises(): List<Exercise> = listOf(
        Exercise(
            id = "jp_u3_learn1",
            type = ExerciseType.LEARN_CARD,
            tag = "LEARN FIRST • TRAVEL",
            prompt = "Meet a key travel word",
            targetText = "えき",
            romaji = "eki",
            speakText = "えき",
            speakLocale = jp,
            correctAnswer = "Train station",
            hint = "えき (eki) means train station."
        ),
        Exercise(
            id = "jp_u3_learn_doko",
            type = ExerciseType.LEARN_CARD,
            tag = "LEARN FIRST • TRAVEL",
            prompt = "How to ask 'Where?'",
            targetText = "どこ",
            romaji = "doko",
            speakText = "どこ",
            speakLocale = jp,
            correctAnswer = "Where",
            hint = "Add は どこ です か？ (wa doko desu ka?) after any place to ask where it is."
        ),
        Exercise(
            id = "jp_u3_learn_kuukou",
            type = ExerciseType.LEARN_CARD,
            tag = "LEARN FIRST • TRAVEL",
            prompt = "Meet travel words: Airport & Subway",
            targetText = "くうこう / ちかてつ",
            romaji = "kuukou / chikatetsu",
            speakText = "くうこう、ちかてつ",
            speakLocale = jp,
            correctAnswer = "Airport / Subway",
            hint = "くうこう (kuukou) = airport. ちかてつ (chikatetsu) = subway."
        ),
        Exercise(
            id = "jp_u3_learn_hotel",
            type = ExerciseType.LEARN_CARD,
            tag = "LEARN FIRST • TRAVEL",
            prompt = "Meet a Katakana word: Hotel",
            targetText = "ホテル",
            romaji = "hoteru",
            speakText = "ホテル",
            speakLocale = jp,
            correctAnswer = "Hotel",
            hint = "ホテル (hoteru) is written in Katakana and sounds like 'hotel'."
        ),
        Exercise(
            id = "jp_u3_e1",
            type = ExerciseType.MULTIPLE_CHOICE,
            tag = "QUICK CHECK",
            prompt = "What does えき (eki) mean?",
            targetText = "えき",
            romaji = "eki",
            speakText = "えき",
            speakLocale = jp,
            options = listOf("Train station", "Airport", "Restaurant", "Park"),
            correctAnswer = "Train station"
        ),
        Exercise(
            id = "jp_u3_e2",
            type = ExerciseType.WORD_BANK,
            tag = "TRANSLATE THIS",
            prompt = "Translate this question",
            targetText = "えき は どこ です か？",
            romaji = "eki wa doko desu ka?",
            speakText = "えきはどこですか",
            speakLocale = jp,
            wordBankWords = listOf("Where", "is", "the", "station?", "tea", "big"),
            correctWordSequence = listOf("Where", "is", "the", "station?")
        ),
        Exercise(
            id = "jp_u3_e3",
            type = ExerciseType.MATCH_PAIRS,
            tag = "MATCH PAIRS",
            prompt = "Match travel words",
            speakLocale = jp,
            pairs = listOf(
                MatchPair("えき", "station", "えき"),
                MatchPair("くうこう", "airport", "くうこう"),
                MatchPair("ちかてつ", "subway", "ちかてつ"),
                MatchPair("ホテル", "hotel", "ホテル"),
                MatchPair("どこ", "where", "どこ")
            )
        )
    )

    private fun numbersExercises(): List<Exercise> = listOf(
        Exercise(
            id = "jp_u4_learn1",
            type = ExerciseType.LEARN_CARD,
            tag = "LEARN FIRST • NUMBERS",
            prompt = "Count with Pengo!",
            targetText = "一・二・三・五・十",
            romaji = "ichi (1) • ni (2) • san (3) • go (5) • juu (10)",
            speakText = "いち、に、さん、ご、じゅう",
            speakLocale = jp,
            correctAnswer = "1, 2, 3, 5, 10",
            hint = "一 = 1, 二 = 2, 三 = 3, 五 = 5 (go), 十 = 10 (juu)."
        ),
        Exercise(
            id = "jp_u4_e1",
            type = ExerciseType.MULTIPLE_CHOICE,
            tag = "QUICK CHECK",
            prompt = "What number is さん (san)?",
            targetText = "三 / さん",
            romaji = "san",
            speakText = "さん",
            speakLocale = jp,
            options = listOf("3", "1", "2", "5"),
            correctAnswer = "3"
        ),
        Exercise(
            id = "jp_u4_e2",
            type = ExerciseType.MATCH_PAIRS,
            tag = "MATCH NUMBERS",
            prompt = "Match the kanji & number",
            speakLocale = jp,
            pairs = listOf(
                MatchPair("一", "1 (ichi)", "いち"),
                MatchPair("二", "2 (ni)", "に"),
                MatchPair("三", "3 (san)", "さん"),
                MatchPair("五", "5 (go)", "ご"),
                MatchPair("十", "10 (juu)", "じゅう")
            )
        ),
        Exercise(
            id = "jp_u4_e3",
            type = ExerciseType.LISTENING,
            tag = "LISTEN & SELECT",
            prompt = "Tap the number you hear",
            targetText = "じゅう",
            romaji = "juu",
            speakText = "じゅう",
            speakLocale = jp,
            options = listOf("10", "3", "7", "2"),
            correctAnswer = "10"
        )
    )

    private val greenTop = Color(0xFF58CC02)
    private val greenLip = Color(0xFF46A302)
    private val blueTop = Color(0xFF1CB0F6)
    private val blueLip = Color(0xFF1899D6)
    private val purpleTop = Color(0xFFA56EFF)
    private val purpleLip = Color(0xFF8549BA)
    private val goldTop = Color(0xFFFFC800)
    private val goldLip = Color(0xFFDAA500)

    private fun ensureLearnFirst(list: List<Exercise>): List<Exercise> {
        val (learns, quizzes) = list.partition { it.type == ExerciseType.LEARN_CARD }
        return learns + quizzes
    }

    private fun buildSectionNodes(prefix: String, exA: List<Exercise>, exB: List<Exercise>, titleA: String, titleB: String): List<PathNodeData> {
        val orderedA = ensureLearnFirst(exA)
        val orderedB = ensureLearnFirst(exB)
        val trophyMix = ensureLearnFirst(orderedA + orderedB.take(2)).distinctBy { it.id }
        return listOf(
            PathNodeData(0, titleA, PathNodeType.STAR, orderedA, xpReward = 15),
            PathNodeData(1, "Quick Practice", PathNodeType.AUDIO, orderedB, xpReward = 15),
            PathNodeData(2, "Story Read", PathNodeType.BOOK, orderedA, xpReward = 20),
            PathNodeData(3, "Penguin Bonus", PathNodeType.PENGUIN_CHECKPOINT, orderedB, xpReward = 20),
            PathNodeData(4, "Treasure Chest", PathNodeType.CHEST, emptyList(), rewardGems = 45, xpReward = 10),
            PathNodeData(5, titleB, PathNodeType.TROPHY, trophyMix, xpReward = 30)
        )
    }

    val course: CourseData = CourseData(
        id = "japanese",
        name = "Japanese",
        nativeSubtitle = "日本語 • Hiragana, Katakana & Kanji",
        kind = CourseKind.LANGUAGE,
        flagCode = "JP",
        locale = jp,
        accentColor = Color(0xFFFF4B4B),
        offlineSizeMb = 18,
        sections = listOf(
            SectionData(
                index = 0,
                title = "Section 1",
                scoreRangeLabel = "1 to 9",
                sampleTarget = "こんにちは！",
                sampleReading = "ko n ni chi wa",
                sampleMeaning = "Hello!",
                mood = PenguinMood.WAVE,
                units = listOf(
                    UnitData(
                        index = 0,
                        title = "Order food and drinks",
                        subtitle = "Section 1, Unit 1",
                        accentColor = greenTop,
                        accentLipColor = greenLip,
                        nodes = buildSectionNodes("s0u0", orderFoodExercises(), greetingsExercises(), "Order food & drinks", "Unit 1 Trophy"),
                        guidePhrases = listOf(
                            GuidePhrase("おちゃ ください。", "ocha kudasai.", "Green tea, please.", "Use ください (kudasai) to politely ask for an item."),
                            GuidePhrase("みず と すし", "mizu to sushi", "Water and sushi", "と (to) connects nouns just like 'and'."),
                            GuidePhrase("ごはん", "gohan", "Rice / a meal", "Gohan means cooked rice and also refers to a meal!")
                        )
                    ),
                    UnitData(
                        index = 1,
                        title = "Greet people politely",
                        subtitle = "Section 1, Unit 2",
                        accentColor = blueTop,
                        accentLipColor = blueLip,
                        nodes = buildSectionNodes("s0u1", greetingsExercises(), travelExercises(), "Polite greetings", "Unit 2 Trophy"),
                        guidePhrases = listOf(
                            GuidePhrase("こんにちは", "konnichiwa", "Hello / Good afternoon"),
                            GuidePhrase("おはようございます", "ohayou gozaimasu", "Good morning (polite)"),
                            GuidePhrase("すみません", "sumimasen", "Excuse me / I'm sorry")
                        )
                    )
                )
            ),
            SectionData(
                index = 1,
                title = "Section 2",
                scoreRangeLabel = "10 to 19",
                sampleTarget = "日本ごをべんきょうしたいです。",
                sampleReading = "nihongo o benkyou shitai desu",
                sampleMeaning = "I want to study Japanese.",
                mood = PenguinMood.EXCITED,
                units = listOf(
                    UnitData(
                        index = 0,
                        title = "Ask for directions",
                        subtitle = "Section 2, Unit 1",
                        accentColor = purpleTop,
                        accentLipColor = purpleLip,
                        nodes = buildSectionNodes("s1u0", travelExercises(), numbersExercises(), "Finding the station", "Travel Review"),
                        guidePhrases = listOf(
                            GuidePhrase("えき は どこ です か？", "eki wa doko desu ka?", "Where is the station?"),
                            GuidePhrase("ホテル", "hoteru", "Hotel (written in Katakana)")
                        )
                    )
                )
            ),
            SectionData(
                index = 2,
                title = "Section 3",
                scoreRangeLabel = "20 to 29",
                sampleTarget = "少し日本語が分かります。",
                sampleReading = "sukoshi nihongo ga wakarimasu",
                sampleMeaning = "I understand a little Japanese.",
                mood = PenguinMood.HAPPY,
                units = listOf(
                    UnitData(
                        index = 0,
                        title = "Count and shop",
                        subtitle = "Section 3, Unit 1",
                        accentColor = goldTop,
                        accentLipColor = goldLip,
                        nodes = buildSectionNodes("s2u0", numbersExercises(), orderFoodExercises(), "Numbers & Yen", "Shopping Mastery"),
                        guidePhrases = listOf(
                            GuidePhrase("一・二・三", "ichi, ni, san", "One, two, three"),
                            GuidePhrase("五百円", "gohyaku en", "500 yen")
                        )
                    )
                )
            ),
            SectionData(
                index = 3,
                title = "Section 4",
                scoreRangeLabel = "30 to 59",
                sampleTarget = "少し日本語が話せます。",
                sampleReading = "sukoshi nihongo ga hanasemasu",
                sampleMeaning = "I can speak a little Japanese.",
                mood = PenguinMood.STUDY,
                units = listOf(
                    UnitData(
                        index = 0,
                        title = "Describe your day",
                        subtitle = "Section 4, Unit 1",
                        accentColor = greenTop,
                        accentLipColor = greenLip,
                        nodes = buildSectionNodes("s3u0", greetingsExercises(), travelExercises(), "Daily routines", "Routine Champion"),
                        guidePhrases = listOf(
                            GuidePhrase("まいにち べんきょう します", "mainichi benkyou shimasu", "I study every day.")
                        )
                    )
                )
            ),
            SectionData(
                index = 4,
                title = "Section 5",
                scoreRangeLabel = "60 to 79",
                sampleTarget = "日本語で日常会話ができます。",
                sampleReading = "nihongo de nichijou kaiwa ga dekimasu",
                sampleMeaning = "I can hold everyday conversations.",
                mood = PenguinMood.EXCITED,
                units = listOf(
                    UnitData(
                        index = 0,
                        title = "Everyday conversations",
                        subtitle = "Section 5, Unit 1",
                        accentColor = blueTop,
                        accentLipColor = blueLip,
                        nodes = buildSectionNodes("s4u0", orderFoodExercises(), greetingsExercises(), "Cafe chat", "Conversation Pro"),
                        guidePhrases = listOf(
                            GuidePhrase("いっしょに いきましょう", "issho ni ikimashou", "Let's go together!")
                        )
                    )
                )
            ),
            SectionData(
                index = 5,
                title = "Section 6",
                scoreRangeLabel = "80 to 99",
                sampleTarget = "場面によって色々な表現を使えます。",
                sampleReading = "bamen ni yotte iroiro na hyougen o tsukaemasu",
                sampleMeaning = "Use varied expressions for every situation.",
                mood = PenguinMood.COOL,
                units = listOf(
                    UnitData(
                        index = 0,
                        title = "Natural expressions",
                        subtitle = "Section 6, Unit 1",
                        accentColor = purpleTop,
                        accentLipColor = purpleLip,
                        nodes = buildSectionNodes("s5u0", travelExercises(), orderFoodExercises(), "Polite vs casual", "Expression Master"),
                        guidePhrases = listOf(
                            GuidePhrase("よろしく おねがいします", "yoroshiku onegaishimasu", "Nice to meet you / Please take care of it.")
                        )
                    )
                )
            ),
            SectionData(
                index = 6,
                title = "Section 7",
                scoreRangeLabel = "100 to 114",
                sampleTarget = "自分の目標や抽象的な話題について述べられます。",
                sampleReading = "jibun no mokuhyou ya chuushouteki na wadai",
                sampleMeaning = "Discuss your goals and deeper topics.",
                mood = PenguinMood.EXCITED,
                units = listOf(
                    UnitData(
                        index = 0,
                        title = "Dreams and goals",
                        subtitle = "Section 7, Unit 1",
                        accentColor = goldTop,
                        accentLipColor = goldLip,
                        nodes = buildSectionNodes("s6u0", numbersExercises(), greetingsExercises(), "Future plans", "Goals Trophy"),
                        guidePhrases = listOf(
                            GuidePhrase("もくひょう が あります", "mokuhyou ga arimasu", "I have a goal.")
                        )
                    )
                )
            ),
            SectionData(
                index = 7,
                title = "Section 8",
                scoreRangeLabel = "115 to 128",
                sampleTarget = "流暢に様々な話題について述べることができます。",
                sampleReading = "ryuuchou ni samazama na wadai ni tsuite",
                sampleMeaning = "Speak fluently across a wide range of topics!",
                mood = PenguinMood.QUEST,
                units = listOf(
                    UnitData(
                        index = 0,
                        title = "Fluent mastery",
                        subtitle = "Section 8, Unit 1",
                        accentColor = greenTop,
                        accentLipColor = greenLip,
                        nodes = buildSectionNodes("s7u0", orderFoodExercises(), travelExercises(), "Mastery challenge", "Penguin Crown"),
                        guidePhrases = listOf(
                            GuidePhrase("おめでとう ございます！", "omedetou gozaimasu!", "Congratulations!")
                        )
                    )
                )
            )
        )
    )
}
