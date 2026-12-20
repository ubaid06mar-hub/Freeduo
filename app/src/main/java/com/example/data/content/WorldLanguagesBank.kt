package com.example.data.content

import androidx.compose.ui.graphics.Color
import com.example.data.model.CourseData

object WorldLanguagesBank {
    private val specs: List<LanguageCourseSpec> = listOf(
        LanguageCourseSpec("german", "German", "Deutsch", "DE", "de-DE", Color(0xFFFFC800), "European", listOf(
            VocabItem("Hallo", "HAH-loh", "Hello"),
            VocabItem("Danke", "DAHN-keh", "Thank you"),
            VocabItem("Bitte", "BIT-teh", "Please"),
            VocabItem("Wasser", "VAH-ser", "Water"),
            VocabItem("Brot", "broht", "Bread"),
            VocabItem("Guten Morgen", "GOO-ten MOR-gen", "Good morning"),
            VocabItem("Auf Wiedersehen", "owf VEE-der-zayn", "Goodbye"),
            VocabItem("Ja", "yah", "Yes"),
            VocabItem("Nein", "nine", "No"),
            VocabItem("Freund", "froynd", "Friend")
        )),
        LanguageCourseSpec("italian", "Italian", "Italiano", "IT", "it-IT", Color(0xFF00A859), "European", listOf(
            VocabItem("Ciao", "chow", "Hello"),
            VocabItem("Grazie", "GRAH-tsyeh", "Thank you"),
            VocabItem("Per favore", "per fah-VOH-reh", "Please"),
            VocabItem("Acqua", "AHK-wah", "Water"),
            VocabItem("Pane", "PAH-neh", "Bread"),
            VocabItem("Buongiorno", "bwon-JOR-noh", "Good morning"),
            VocabItem("Arrivederci", "ah-ree-veh-DER-chee", "Goodbye"),
            VocabItem("Sì", "see", "Yes"),
            VocabItem("No", "noh", "No"),
            VocabItem("Amico", "ah-MEE-koh", "Friend")
        )),
        LanguageCourseSpec("portuguese", "Portuguese", "Português", "BR", "pt-BR", Color(0xFF009B3A), "Popular", listOf(
            VocabItem("Olá", "oh-LAH", "Hello"),
            VocabItem("Obrigado", "oh-bree-GAH-doo", "Thank you"),
            VocabItem("Por favor", "por fah-VOR", "Please"),
            VocabItem("Água", "AH-gwah", "Water"),
            VocabItem("Pão", "pown", "Bread"),
            VocabItem("Bom dia", "bon DEE-ah", "Good morning"),
            VocabItem("Tchau", "chow", "Goodbye"),
            VocabItem("Sim", "seeng", "Yes"),
            VocabItem("Não", "nown", "No"),
            VocabItem("Amigo", "ah-MEE-goo", "Friend")
        )),
        LanguageCourseSpec("korean", "Korean", "한국어", "KR", "ko-KR", Color(0xFF1CB0F6), "Asian", listOf(
            VocabItem("안녕하세요", "an-nyeong-ha-se-yo", "Hello"),
            VocabItem("감사합니다", "gam-sa-ham-ni-da", "Thank you"),
            VocabItem("물", "mul", "Water"),
            VocabItem("밥", "bap", "Rice"),
            VocabItem("네", "ne", "Yes"),
            VocabItem("아니요", "a-ni-yo", "No"),
            VocabItem("친구", "chin-gu", "Friend"),
            VocabItem("사랑", "sa-rang", "Love"),
            VocabItem("책", "chaek", "Book"),
            VocabItem("집", "jip", "House")
        )),
        LanguageCourseSpec("chinese", "Chinese", "中文 (Mandarin)", "CN", "zh-CN", Color(0xFFEF4135), "Asian", listOf(
            VocabItem("你好", "nǐ hǎo", "Hello"),
            VocabItem("谢谢", "xièxie", "Thank you"),
            VocabItem("请", "qǐng", "Please"),
            VocabItem("水", "shuǐ", "Water"),
            VocabItem("茶", "chá", "Tea"),
            VocabItem("早上好", "zǎoshang hǎo", "Good morning"),
            VocabItem("再见", "zàijiàn", "Goodbye"),
            VocabItem("是", "shì", "Yes"),
            VocabItem("不是", "bú shì", "No"),
            VocabItem("朋友", "péngyou", "Friend")
        )),
        LanguageCourseSpec("cantonese", "Cantonese", "廣東話", "HK", "zh-HK", Color(0xFFFF4B4B), "Asian", listOf(
            VocabItem("你好", "néih hóu", "Hello"),
            VocabItem("多謝", "dō jeh", "Thank you"),
            VocabItem("唔該", "m̀h gōi", "Please"),
            VocabItem("水", "séui", "Water"),
            VocabItem("茶", "chàh", "Tea"),
            VocabItem("早晨", "jóu sàhn", "Good morning"),
            VocabItem("拜拜", "bāai bāai", "Goodbye"),
            VocabItem("係", "haih", "Yes"),
            VocabItem("唔係", "m̀h haih", "No")
        )),
        LanguageCourseSpec("russian", "Russian", "Русский", "RU", "ru-RU", Color(0xFF1CB0F6), "European", listOf(
            VocabItem("Привет", "pree-VYET", "Hello"),
            VocabItem("Спасибо", "spah-SEE-bah", "Thank you"),
            VocabItem("Пожалуйста", "pah-ZHAH-loos-tah", "Please"),
            VocabItem("Вода", "vah-DAH", "Water"),
            VocabItem("Хлеб", "khlyep", "Bread"),
            VocabItem("Доброе утро", "DOH-bro-yeh OO-tro", "Good morning"),
            VocabItem("Пока", "pah-KAH", "Goodbye"),
            VocabItem("Да", "dah", "Yes"),
            VocabItem("Нет", "nyet", "No"),
            VocabItem("Друг", "drook", "Friend")
        )),
        LanguageCourseSpec("arabic", "Arabic", "العربية", "SA", "ar-SA", Color(0xFF00A859), "Popular", listOf(
            VocabItem("مرحبا", "mar-ha-ban", "Hello"),
            VocabItem("شكرا", "shuk-ran", "Thank you"),
            VocabItem("من فضلك", "min fad-lak", "Please"),
            VocabItem("ماء", "maa", "Water"),
            VocabItem("خبز", "khubz", "Bread"),
            VocabItem("صباح الخير", "sa-bah al-khayr", "Good morning"),
            VocabItem("مع السلامة", "ma'a as-sa-la-ma", "Goodbye"),
            VocabItem("نعم", "na'am", "Yes"),
            VocabItem("لا", "laa", "No"),
            VocabItem("صديق", "sa-deeq", "Friend")
        )),
        LanguageCourseSpec("hindi", "Hindi", "हिन्दी", "IN", "hi-IN", Color(0xFFFF9600), "Asian", listOf(
            VocabItem("नमस्ते", "na-mas-te", "Hello"),
            VocabItem("धन्यवाद", "dhan-ya-vaad", "Thank you"),
            VocabItem("कृपया", "kri-pa-ya", "Please"),
            VocabItem("पानी", "paa-nee", "Water"),
            VocabItem("चाय", "chaay", "Tea"),
            VocabItem("सुप्रभात", "su-pra-bhaat", "Good morning"),
            VocabItem("अलविदा", "al-vi-daa", "Goodbye"),
            VocabItem("हाँ", "haan", "Yes"),
            VocabItem("नहीं", "na-heen", "No"),
            VocabItem("दोस्त", "dost", "Friend")
        )),
        LanguageCourseSpec("urdu", "Urdu", "اردو", "PK", "ur-PK", Color(0xFF009B76), "Asian", listOf(
            VocabItem("السلام علیکم", "as-sa-laa-mu a-lai-kum", "Hello"),
            VocabItem("شکریہ", "shuk-ri-ya", "Thank you"),
            VocabItem("پانی", "paa-nee", "Water"),
            VocabItem("چائے", "chaay", "Tea"),
            VocabItem("روٹی", "ro-tee", "Bread"),
            VocabItem("جی ہاں", "jee haan", "Yes"),
            VocabItem("نہیں", "na-heen", "No"),
            VocabItem("دوست", "dost", "Friend"),
            VocabItem("کتاب", "ki-taab", "Book")
        )),
        LanguageCourseSpec("bengali", "Bengali", "বাংলা", "BD", "bn-BD", Color(0xFF00A859), "Asian", listOf(
            VocabItem("নমস্কার", "no-mosh-kaar", "Hello"),
            VocabItem("ধন্যবাদ", "dhon-no-baad", "Thank you"),
            VocabItem("জল", "jol", "Water"),
            VocabItem("চা", "chaa", "Tea"),
            VocabItem("হ্যাঁ", "hyan", "Yes"),
            VocabItem("না", "naa", "No"),
            VocabItem("বন্ধু", "bon-dhu", "Friend"),
            VocabItem("বই", "boi", "Book")
        )),
        LanguageCourseSpec("tamil", "Tamil", "தமிழ்", "IN", "ta-IN", Color(0xFFFF86D0), "Asian", listOf(
            VocabItem("வணக்கம்", "va-nak-kam", "Hello"),
            VocabItem("நன்றி", "nan-ri", "Thank you"),
            VocabItem("தண்ணீர்", "than-neer", "Water"),
            VocabItem("ஆம்", "aam", "Yes"),
            VocabItem("இல்லை", "il-lai", "No"),
            VocabItem("நண்பர்", "nan-bar", "Friend"),
            VocabItem("வீடு", "vee-du", "House"),
            VocabItem("புத்தகம்", "puth-tha-gam", "Book")
        )),
        LanguageCourseSpec("telugu", "Telugu", "తెలుగు", "IN", "te-IN", Color(0xFF1CB0F6), "Asian", listOf(
            VocabItem("నమస్కారం", "na-mas-kaa-ram", "Hello"),
            VocabItem("ధన్యవాదాలు", "dhan-ya-vaa-daa-lu", "Thank you"),
            VocabItem("నీరు", "nee-ru", "Water"),
            VocabItem("అవును", "a-vu-nu", "Yes"),
            VocabItem("కాదు", "kaa-du", "No"),
            VocabItem("స్నేహితుడు", "sne-hi-tu-du", "Friend"),
            VocabItem("పుస్తకం", "pus-ta-kam", "Book")
        )),
        LanguageCourseSpec("marathi", "Marathi", "मराठी", "IN", "mr-IN", Color(0xFFFF9600), "Asian", listOf(
            VocabItem("नमस्कार", "na-mas-kaar", "Hello"),
            VocabItem("धन्यवाद", "dhan-ya-vaad", "Thank you"),
            VocabItem("पाणी", "paa-nee", "Water"),
            VocabItem("होय", "hoy", "Yes"),
            VocabItem("नाही", "naa-hee", "No"),
            VocabItem("मित्र", "mi-tra", "Friend"),
            VocabItem("घर", "ghar", "House")
        )),
        LanguageCourseSpec("punjabi", "Punjabi", "ਪੰਜਾਬੀ", "IN", "pa-IN", Color(0xFFFFC800), "Asian", listOf(
            VocabItem("ਸਤ ਸ੍ਰੀ ਅਕਾਲ", "sat sri a-kaal", "Hello"),
            VocabItem("ਧੰਨਵਾਦ", "dhan-vaad", "Thank you"),
            VocabItem("ਪਾਣੀ", "paa-nee", "Water"),
            VocabItem("ਚਾਹ", "chaah", "Tea"),
            VocabItem("ਹਾਂ", "haan", "Yes"),
            VocabItem("ਨਹੀਂ", "na-heen", "No"),
            VocabItem("ਦੋਸਤ", "dost", "Friend")
        )),
        LanguageCourseSpec("turkish", "Turkish", "Türkçe", "TR", "tr-TR", Color(0xFFFF4B4B), "European", listOf(
            VocabItem("Merhaba", "mer-ha-BAH", "Hello"),
            VocabItem("Teşekkürler", "teh-shek-koor-LER", "Thank you"),
            VocabItem("Lütfen", "LOOT-fen", "Please"),
            VocabItem("Su", "soo", "Water"),
            VocabItem("Ekmek", "ek-MEK", "Bread"),
            VocabItem("Günaydın", "goo-NAY-dun", "Good morning"),
            VocabItem("Hoşça kal", "hosh-cha kahl", "Goodbye"),
            VocabItem("Evet", "eh-VET", "Yes"),
            VocabItem("Hayır", "ha-YER", "No"),
            VocabItem("Arkadaş", "ar-ka-DASH", "Friend")
        )),
        LanguageCourseSpec("dutch", "Dutch", "Nederlands", "NL", "nl-NL", Color(0xFFFF9600), "European", listOf(
            VocabItem("Hallo", "HAH-loh", "Hello"),
            VocabItem("Dank je", "dahnk yuh", "Thank you"),
            VocabItem("Alsjeblieft", "als-yuh-BLEEFT", "Please"),
            VocabItem("Water", "VAH-ter", "Water"),
            VocabItem("Brood", "broht", "Bread"),
            VocabItem("Goedemorgen", "KHOO-duh-mor-khen", "Good morning"),
            VocabItem("Tot ziens", "toht seens", "Goodbye"),
            VocabItem("Ja", "yah", "Yes"),
            VocabItem("Nee", "nay", "No"),
            VocabItem("Vriend", "vreend", "Friend")
        )),
        LanguageCourseSpec("swedish", "Swedish", "Svenska", "SE", "sv-SE", Color(0xFF1CB0F6), "European", listOf(
            VocabItem("Hej", "hay", "Hello"),
            VocabItem("Tack", "tahk", "Thank you"),
            VocabItem("Vatten", "VAH-ten", "Water"),
            VocabItem("Bröd", "bruhd", "Bread"),
            VocabItem("God morgon", "goo MOR-gon", "Good morning"),
            VocabItem("Hej då", "hay doh", "Goodbye"),
            VocabItem("Ja", "yah", "Yes"),
            VocabItem("Nej", "nay", "No"),
            VocabItem("Vän", "vehn", "Friend")
        )),
        LanguageCourseSpec("norwegian", "Norwegian", "Norsk", "NO", "nb-NO", Color(0xFFEF4135), "European", listOf(
            VocabItem("Hei", "hay", "Hello"),
            VocabItem("Takk", "tahk", "Thank you"),
            VocabItem("Vann", "vahn", "Water"),
            VocabItem("Brød", "bruh", "Bread"),
            VocabItem("God morgen", "goo MOR-gen", "Good morning"),
            VocabItem("Ha det", "HAH deh", "Goodbye"),
            VocabItem("Ja", "yah", "Yes"),
            VocabItem("Nei", "nay", "No"),
            VocabItem("Venn", "vehn", "Friend")
        )),
        LanguageCourseSpec("danish", "Danish", "Dansk", "DK", "da-DK", Color(0xFFEF4135), "European", listOf(
            VocabItem("Hej", "hi", "Hello"),
            VocabItem("Tak", "tahk", "Thank you"),
            VocabItem("Vand", "van", "Water"),
            VocabItem("Brød", "bruh", "Bread"),
            VocabItem("Godmorgen", "go-MOR-n", "Good morning"),
            VocabItem("Farvel", "far-VEL", "Goodbye"),
            VocabItem("Ja", "yah", "Yes"),
            VocabItem("Nej", "nigh", "No"),
            VocabItem("Ven", "vehn", "Friend")
        )),
        LanguageCourseSpec("finnish", "Finnish", "Suomi", "FI", "fi-FI", Color(0xFF1CB0F6), "European", listOf(
            VocabItem("Hei", "hay", "Hello"),
            VocabItem("Kiitos", "KEE-tohs", "Thank you"),
            VocabItem("Vesi", "VEH-see", "Water"),
            VocabItem("Leipä", "LAY-pah", "Bread"),
            VocabItem("Huomenta", "HWOH-men-tah", "Good morning"),
            VocabItem("Näkemiin", "NAH-keh-meen", "Goodbye"),
            VocabItem("Kyllä", "KOOL-lah", "Yes"),
            VocabItem("Ei", "ay", "No"),
            VocabItem("Ystävä", "OOS-tah-vah", "Friend")
        )),
        LanguageCourseSpec("polish", "Polish", "Polski", "PL", "pl-PL", Color(0xFFFF4B4B), "European", listOf(
            VocabItem("Cześć", "cheshch", "Hello"),
            VocabItem("Dziękuję", "jen-KOO-yeh", "Thank you"),
            VocabItem("Proszę", "PRO-sheh", "Please"),
            VocabItem("Woda", "VOH-dah", "Water"),
            VocabItem("Chleb", "khlep", "Bread"),
            VocabItem("Dzień dobry", "jen DOH-bri", "Good morning"),
            VocabItem("Do widzenia", "doh veed-ZEH-nyah", "Goodbye"),
            VocabItem("Tak", "tahk", "Yes"),
            VocabItem("Nie", "nyeh", "No")
        )),
        LanguageCourseSpec("czech", "Czech", "Čeština", "CZ", "cs-CZ", Color(0xFF1CB0F6), "European", listOf(
            VocabItem("Ahoj", "ah-HOY", "Hello"),
            VocabItem("Děkuji", "DYEH-koo-yee", "Thank you"),
            VocabItem("Prosím", "PRO-seem", "Please"),
            VocabItem("Voda", "VOH-dah", "Water"),
            VocabItem("Chléb", "khlep", "Bread"),
            VocabItem("Dobré ráno", "DOH-breh RAH-no", "Good morning"),
            VocabItem("Na shledanou", "nah SKHLEH-dah-noh", "Goodbye"),
            VocabItem("Ano", "AH-no", "Yes"),
            VocabItem("Ne", "neh", "No")
        )),
        LanguageCourseSpec("greek", "Greek", "Ελληνικά", "GR", "el-GR", Color(0xFF1CB0F6), "European", listOf(
            VocabItem("Γεια σου", "YAH soo", "Hello"),
            VocabItem("Ευχαριστώ", "ef-kha-rees-TOH", "Thank you"),
            VocabItem("Παρακαλώ", "pa-ra-ka-LOH", "Please"),
            VocabItem("Νερό", "neh-ROH", "Water"),
            VocabItem("Ψωμί", "psoh-MEE", "Bread"),
            VocabItem("Καλημέρα", "ka-lee-MEH-ra", "Good morning"),
            VocabItem("Αντίο", "an-DEE-oh", "Goodbye"),
            VocabItem("Ναι", "neh", "Yes"),
            VocabItem("Όχι", "OH-khee", "No")
        )),
        LanguageCourseSpec("ukrainian", "Ukrainian", "Українська", "UA", "uk-UA", Color(0xFFFFC800), "European", listOf(
            VocabItem("Привіт", "pri-VEET", "Hello"),
            VocabItem("Дякую", "DYA-koo-yoo", "Thank you"),
            VocabItem("Будь ласка", "bood LAS-ka", "Please"),
            VocabItem("Вода", "voh-DAH", "Water"),
            VocabItem("Хліб", "khleeb", "Bread"),
            VocabItem("Доброго ранку", "DOH-bro-ho RAHN-koo", "Good morning"),
            VocabItem("До побачення", "doh poh-BAH-chen-nya", "Goodbye"),
            VocabItem("Так", "tahk", "Yes"),
            VocabItem("Ні", "nee", "No")
        )),
        LanguageCourseSpec("romanian", "Romanian", "Română", "RO", "ro-RO", Color(0xFFFFC800), "European", listOf(
            VocabItem("Salut", "sah-LOOT", "Hello"),
            VocabItem("Mulțumesc", "mool-tsoo-MESK", "Thank you"),
            VocabItem("Te rog", "teh rohg", "Please"),
            VocabItem("Apă", "AH-puh", "Water"),
            VocabItem("Pâine", "PUY-neh", "Bread"),
            VocabItem("Bună dimineața", "BOO-nuh dee-mee-NYAH-tsa", "Good morning"),
            VocabItem("La revedere", "lah reh-veh-DEH-reh", "Goodbye"),
            VocabItem("Da", "dah", "Yes"),
            VocabItem("Nu", "noo", "No")
        )),
        LanguageCourseSpec("hungarian", "Hungarian", "Magyar", "HU", "hu-HU", Color(0xFF00A859), "European", listOf(
            VocabItem("Szia", "SEE-ah", "Hello"),
            VocabItem("Köszönöm", "KUH-suh-nuhm", "Thank you"),
            VocabItem("Kérem", "KAY-rem", "Please"),
            VocabItem("Víz", "veez", "Water"),
            VocabItem("Kenyér", "KEH-nyayr", "Bread"),
            VocabItem("Jó reggelt", "yoh REG-gelt", "Good morning"),
            VocabItem("Viszlát", "VEES-laht", "Goodbye"),
            VocabItem("Igen", "EE-gen", "Yes"),
            VocabItem("Nem", "nem", "No")
        )),
        LanguageCourseSpec("vietnamese", "Vietnamese", "Tiếng Việt", "VN", "vi-VN", Color(0xFFEF4135), "Asian", listOf(
            VocabItem("Xin chào", "sin CHOW", "Hello"),
            VocabItem("Cảm ơn", "kahm UHN", "Thank you"),
            VocabItem("Nước", "nuhk", "Water"),
            VocabItem("Cơm", "kuhm", "Rice"),
            VocabItem("Chào buổi sáng", "chow BWOY sahng", "Good morning"),
            VocabItem("Tạm biệt", "tahm BYET", "Goodbye"),
            VocabItem("Có", "koh", "Yes"),
            VocabItem("Không", "khong", "No"),
            VocabItem("Bạn", "bahn", "Friend")
        )),
        LanguageCourseSpec("thai", "Thai", "ไทย", "TH", "th-TH", Color(0xFFA56EFF), "Asian", listOf(
            VocabItem("สวัสดี", "sa-wat-dee", "Hello"),
            VocabItem("ขอบคุณ", "khob-khun", "Thank you"),
            VocabItem("น้ำ", "nam", "Water"),
            VocabItem("ข้าว", "khao", "Rice"),
            VocabItem("ใช่", "chai", "Yes"),
            VocabItem("ไม่", "mai", "No"),
            VocabItem("เพื่อน", "phuean", "Friend"),
            VocabItem("บ้าน", "baan", "House")
        )),
        LanguageCourseSpec("indonesian", "Indonesian", "Bahasa Indonesia", "ID", "id-ID", Color(0xFFFF4B4B), "Asian", listOf(
            VocabItem("Halo", "HAH-loh", "Hello"),
            VocabItem("Terima kasih", "teh-REE-mah KAH-see", "Thank you"),
            VocabItem("Tolong", "TOH-long", "Please"),
            VocabItem("Air", "AH-eer", "Water"),
            VocabItem("Nasi", "NAH-see", "Rice"),
            VocabItem("Selamat pagi", "seh-LAH-maht PAH-gee", "Good morning"),
            VocabItem("Sampai jumpa", "SAHM-pai JOOM-pah", "Goodbye"),
            VocabItem("Ya", "yah", "Yes"),
            VocabItem("Tidak", "TEE-dahk", "No")
        )),
        LanguageCourseSpec("malay", "Malay", "Bahasa Melayu", "MY", "ms-MY", Color(0xFF1CB0F6), "Asian", listOf(
            VocabItem("Hai", "hai", "Hello"),
            VocabItem("Terima kasih", "teh-REE-mah KAH-seh", "Thank you"),
            VocabItem("Tolong", "TOH-long", "Please"),
            VocabItem("Air", "AH-eer", "Water"),
            VocabItem("Roti", "ROH-tee", "Bread"),
            VocabItem("Selamat pagi", "seh-LAH-maht PAH-gee", "Good morning"),
            VocabItem("Ya", "yah", "Yes"),
            VocabItem("Tidak", "TEE-dahk", "No")
        )),
        LanguageCourseSpec("tagalog", "Tagalog", "Filipino", "PH", "fil-PH", Color(0xFF1CB0F6), "Asian", listOf(
            VocabItem("Kumusta", "koo-moos-TAH", "Hello"),
            VocabItem("Salamat", "sah-LAH-maht", "Thank you"),
            VocabItem("Pakiusap", "pah-kee-OO-sahp", "Please"),
            VocabItem("Tubig", "TOO-beeg", "Water"),
            VocabItem("Tinapay", "tee-NAH-pai", "Bread"),
            VocabItem("Magandang umaga", "mah-gahn-DAHNG oo-MAH-gah", "Good morning"),
            VocabItem("Paalam", "pah-AH-lahm", "Goodbye"),
            VocabItem("Oo", "OH-oh", "Yes"),
            VocabItem("Hindi", "heen-DEE", "No")
        )),
        LanguageCourseSpec("swahili", "Swahili", "Kiswahili", "KE", "sw-KE", Color(0xFF00A859), "World", listOf(
            VocabItem("Jambo", "JAHM-boh", "Hello"),
            VocabItem("Asante", "ah-SAHN-teh", "Thank you"),
            VocabItem("Tafadhali", "tah-fah-DHAH-lee", "Please"),
            VocabItem("Maji", "MAH-jee", "Water"),
            VocabItem("Mkate", "mm-KAH-teh", "Bread"),
            VocabItem("Habari za asubuhi", "ha-BAH-ree za a-su-BOO-hee", "Good morning"),
            VocabItem("Kwaheri", "kwah-HEH-ree", "Goodbye"),
            VocabItem("Ndiyo", "nn-DEE-yoh", "Yes"),
            VocabItem("Hapana", "ha-PAH-nah", "No")
        )),
        LanguageCourseSpec("hebrew", "Hebrew", "עברית", "IL", "he-IL", Color(0xFF1CB0F6), "World", listOf(
            VocabItem("שלום", "sha-LOM", "Hello"),
            VocabItem("תודה", "toh-DAH", "Thank you"),
            VocabItem("בבקשה", "be-va-ka-SHAH", "Please"),
            VocabItem("מים", "MAH-yeem", "Water"),
            VocabItem("לחם", "LEH-khem", "Bread"),
            VocabItem("בוקר טוב", "BOH-ker tov", "Good morning"),
            VocabItem("כן", "ken", "Yes"),
            VocabItem("לא", "loh", "No")
        )),
        LanguageCourseSpec("persian", "Persian", "فارسی (Farsi)", "IR", "fa-IR", Color(0xFF00A859), "World", listOf(
            VocabItem("سلام", "sa-LAAM", "Hello"),
            VocabItem("ممنون", "mam-NOON", "Thank you"),
            VocabItem("لطفاً", "lot-FAN", "Please"),
            VocabItem("آب", "aab", "Water"),
            VocabItem("نان", "naan", "Bread"),
            VocabItem("صبح بخیر", "sobh be-KHAYR", "Good morning"),
            VocabItem("بله", "ba-LEH", "Yes"),
            VocabItem("نه", "na", "No")
        )),
        LanguageCourseSpec("irish", "Irish", "Gaeilge", "IE", "ga-IE", Color(0xFF00A859), "European", listOf(
            VocabItem("Dia dhuit", "DEE-ah ghwit", "Hello"),
            VocabItem("Go raibh maith agat", "guh rev mah ah-guht", "Thank you"),
            VocabItem("Uisce", "ISH-keh", "Water"),
            VocabItem("Arán", "ah-RAHN", "Bread"),
            VocabItem("Slán", "slahn", "Goodbye"),
            VocabItem("Cara", "KAH-rah", "Friend"),
            VocabItem("Leabhar", "LOH-war", "Book")
        )),
        LanguageCourseSpec("welsh", "Welsh", "Cymraeg", "GB", "cy-GB", Color(0xFFEF4135), "World", listOf(
            VocabItem("Helo", "HEH-loh", "Hello"),
            VocabItem("Diolch", "DEE-olkh", "Thank you"),
            VocabItem("Dŵr", "door", "Water"),
            VocabItem("Bara", "BAH-rah", "Bread"),
            VocabItem("Bore da", "BOH-reh dah", "Good morning"),
            VocabItem("Hwyl", "hool", "Goodbye"),
            VocabItem("Ffrind", "freend", "Friend")
        )),
        LanguageCourseSpec("scottish_gaelic", "Scottish Gaelic", "Gàidhlig", "GB", "gd-GB", Color(0xFF1CB0F6), "World", listOf(
            VocabItem("Halò", "ha-LOH", "Hello"),
            VocabItem("Tapadh leat", "TAH-pah lat", "Thank you"),
            VocabItem("Uisge", "OOSH-geh", "Water"),
            VocabItem("Aran", "AH-ran", "Bread"),
            VocabItem("Madainn mhath", "MAH-tin vah", "Good morning"),
            VocabItem("Tìoraidh", "CHEE-ree", "Goodbye"),
            VocabItem("Caraid", "KAH-rich", "Friend")
        )),
        LanguageCourseSpec("latin", "Latin", "Lingua Latina", "LA", "la", Color(0xFFFFC800), "World", listOf(
            VocabItem("Salve", "SAHL-weh", "Hello"),
            VocabItem("Gratias", "GRAH-tee-ahs", "Thank you"),
            VocabItem("Aqua", "AH-kwah", "Water"),
            VocabItem("Panis", "PAH-nis", "Bread"),
            VocabItem("Vale", "WAH-leh", "Goodbye"),
            VocabItem("Amicus", "ah-MEE-koos", "Friend"),
            VocabItem("Liber", "LEE-ber", "Book"),
            VocabItem("Domus", "DOH-moos", "House")
        )),
        LanguageCourseSpec("icelandic", "Icelandic", "Íslenska", "IS", "is-IS", Color(0xFF1CB0F6), "European", listOf(
            VocabItem("Halló", "hah-LOH", "Hello"),
            VocabItem("Takk", "tahk", "Thank you"),
            VocabItem("Vatn", "VAHT-n", "Water"),
            VocabItem("Brauð", "bruhth", "Bread"),
            VocabItem("Góðan daginn", "GOH-than DAH-yin", "Good morning"),
            VocabItem("Bless", "bless", "Goodbye"),
            VocabItem("Já", "yow", "Yes"),
            VocabItem("Nei", "nay", "No")
        )),
        LanguageCourseSpec("catalan", "Catalan", "Català", "ES", "ca-ES", Color(0xFFFF9600), "European", listOf(
            VocabItem("Hola", "OH-lah", "Hello"),
            VocabItem("Gràcies", "GRAH-syehs", "Thank you"),
            VocabItem("Aigua", "EYE-gwah", "Water"),
            VocabItem("Pa", "pah", "Bread"),
            VocabItem("Bon dia", "bon DEE-ah", "Good morning"),
            VocabItem("Adéu", "ah-DEH-oo", "Goodbye"),
            VocabItem("Sí", "see", "Yes"),
            VocabItem("No", "noh", "No")
        )),
        LanguageCourseSpec("esperanto", "Esperanto", "Internacia Lingvo", "EO", "eo", Color(0xFF58CC02), "World", listOf(
            VocabItem("Saluton", "sah-LOO-ton", "Hello"),
            VocabItem("Dankon", "DAHN-kon", "Thank you"),
            VocabItem("Bonvolu", "bon-VOH-loo", "Please"),
            VocabItem("Akvo", "AHK-voh", "Water"),
            VocabItem("Pano", "PAH-noh", "Bread"),
            VocabItem("Bonan matenon", "BOH-nahn mah-TEH-non", "Good morning"),
            VocabItem("Ĝis revido", "jees reh-VEE-doh", "Goodbye"),
            VocabItem("Jes", "yes", "Yes"),
            VocabItem("Ne", "neh", "No")
        ))
    )

    val courses: List<CourseData> = specs.map { CourseGenerator.buildLanguageCourse(it) }
    val specsById: Map<String, LanguageCourseSpec> = specs.associateBy { it.id }
}
