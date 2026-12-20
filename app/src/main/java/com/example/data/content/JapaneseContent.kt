package com.example.data.content

import androidx.compose.ui.graphics.Color
import com.example.data.model.CharacterItem
import com.example.data.model.CourseData
import com.example.data.model.CourseKind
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

    // 48 completely unique Japanese vocabulary items across 6 distinct progressive sections!
    private val japaneseVocab: List<VocabItem> = listOf(
        // Section 1: Food & Drinks
        VocabItem("みず", "mizu", "Water", "Picture a misty cool river."),
        VocabItem("おちゃ", "ocha", "Green tea", "The 'o' prefix makes tea sound polite."),
        VocabItem("すし", "sushi", "Sushi"),
        VocabItem("ごはん", "gohan", "Rice / meal", "Used for both cooked rice and meals in general."),
        VocabItem("ラーメン", "raamen", "Ramen", "Written in Katakana."),
        VocabItem("パン", "pan", "Bread", "Borrowed from Portuguese 'pão'."),
        VocabItem("りんご", "ringo", "Apple"),
        VocabItem("ください", "kudasai", "Please (give me)", "Add after any item to order politely."),

        // Section 2: Greetings & Polite Phrases
        VocabItem("こんにちは", "konnichiwa", "Hello", "Standard daytime greeting."),
        VocabItem("おはようございます", "ohayou gozaimasu", "Good morning"),
        VocabItem("こんばんは", "konbanwa", "Good evening"),
        VocabItem("おやすみなさい", "oyasuminasai", "Good night"),
        VocabItem("ありがとう", "arigatou", "Thank you"),
        VocabItem("すみません", "sumimasen", "Excuse me", "Also used to apologize politely."),
        VocabItem("はい", "hai", "Yes"),
        VocabItem("いいえ", "iie", "No"),

        // Section 3: Travel & Directions
        VocabItem("えき", "eki", "Train station"),
        VocabItem("くうこう", "kuukou", "Airport"),
        VocabItem("ちかてつ", "chikatetsu", "Subway"),
        VocabItem("ホテル", "hoteru", "Hotel"),
        VocabItem("バス", "basu", "Bus"),
        VocabItem("どこ", "doko", "Where"),
        VocabItem("みぎ", "migi", "Right"),
        VocabItem("ひだり", "hidari", "Left"),

        // Section 4: Numbers & Money
        VocabItem("いち", "ichi", "One (1)", "Kanji: 一"),
        VocabItem("に", "ni", "Two (2)", "Kanji: 二"),
        VocabItem("さん", "san", "Three (3)", "Kanji: 三"),
        VocabItem("よん", "yon", "Four (4)", "Kanji: 四"),
        VocabItem("ご", "go", "Five (5)", "Kanji: 五"),
        VocabItem("じゅう", "juu", "Ten (10)", "Kanji: 十"),
        VocabItem("えん", "en", "Yen", "Currency of Japan (¥)."),
        VocabItem("いくら", "ikura", "How much?", "Ask 'Ikura desu ka?' when shopping."),

        // Section 5: People & Family
        VocabItem("かぞく", "kazoku", "Family"),
        VocabItem("ともだち", "tomodachi", "Friend"),
        VocabItem("せんせい", "sensei", "Teacher"),
        VocabItem("がくせい", "gakusei", "Student"),
        VocabItem("はは", "haha", "My mother"),
        VocabItem("ちち", "chichi", "My father"),
        VocabItem("ねこ", "neko", "Cat"),
        VocabItem("いぬ", "inu", "Dog"),

        // Section 6: Daily Verbs & Expressions
        VocabItem("たべる", "taberu", "To eat"),
        VocabItem("のむ", "nomu", "To drink"),
        VocabItem("いく", "iku", "To go"),
        VocabItem("よむ", "yomu", "To read"),
        VocabItem("ねる", "neru", "To sleep"),
        VocabItem("すき", "suki", "Like / favorite"),
        VocabItem("だいじょうぶ", "daijoubu", "It's okay"),
        VocabItem("おめでとう", "omedetou", "Congratulations")
    )

    val course: CourseData = CourseGenerator.buildLanguageCourse(
        LanguageCourseSpec(
            id = "japanese",
            name = "Japanese",
            nativeSubtitle = "日本語 • Hiragana, Katakana & Kanji",
            flagCode = "JP",
            localeTag = "ja-JP",
            accentColor = Color(0xFFFF5A5A),
            region = "Popular",
            vocab = japaneseVocab,
            offlineSizeMb = 18
        )
    )
}
