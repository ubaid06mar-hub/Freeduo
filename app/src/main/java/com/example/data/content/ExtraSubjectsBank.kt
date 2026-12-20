package com.example.data.content

import androidx.compose.ui.graphics.Color
import com.example.data.model.CourseData

object ExtraSubjectsBank {
    val pythonCourse: CourseData = CourseGenerator.buildQuizSubjectCourse(
        id = "python",
        name = "Python Coding",
        subtitle = "Variables, Loops & Functions",
        flagCode = "CODE",
        accentColor = Color(0xFF1CB0F6),
        topics = listOf(
            "Variables & Types" to listOf(
                Triple("Which prints text in Python?", "print()", listOf("echo()", "say()", "write()")),
                Triple("Type of 42 in Python?", "int", listOf("str", "float", "bool")),
                Triple("Type of \"Pengo\" in Python?", "str", listOf("int", "list", "dict")),
                Triple("Boolean true value in Python?", "True", listOf("true", "TRUE", "yes"))
            ),
            "Lists & Dicts" to listOf(
                Triple("First index of a Python list?", "0", listOf("1", "-1", "2")),
                Triple("How to get list length?", "len(x)", listOf("x.size()", "count(x)", "length(x)")),
                Triple("Add item to end of list?", "append()", listOf("push()", "insertEnd()", "add()")),
                Triple("Dictionary brackets symbol?", "{}", listOf("[]", "()", "<>"))
            ),
            "Loops & Logic" to listOf(
                Triple("Equality comparison operator?", "==", listOf("=", "===", "equals")),
                Triple("Keyword to repeat while condition true?", "while", listOf("loop", "repeat", "until")),
                Triple("Exit a loop early keyword?", "break", listOf("stop", "exit", "end")),
                Triple("Branch for another condition?", "elif", listOf("elseif", "else if", "otherwise"))
            ),
            "Functions" to listOf(
                Triple("Keyword to define a function?", "def", listOf("func", "function", "fn")),
                Triple("Send value back from function?", "return", listOf("yieldBack", "give", "send")),
                Triple("Comment symbol in Python?", "#", listOf("//", "--", "/*")),
                Triple("Exponent operator (power)?", "**", listOf("^", "pow", "^^"))
            ),
            "Strings" to listOf(
                Triple("Uppercase a string s?", "s.upper()", listOf("s.cap()", "upper(s)", "s.big()")),
                Triple("Split a string into words?", "s.split()", listOf("s.cut()", "s.break()", "s.divide()")),
                Triple("Prefix for formatted strings?", "f\"...\"", listOf("s\"...\"", "p\"...\"", "t\"...\"")),
                Triple("Join list with commas?", "','.join(lst)", listOf("lst.concat(',')", "merge(lst)", "glue(lst)"))
            ),
            "Clean Code" to listOf(
                Triple("Python indentation standard?", "4 spaces", listOf("2 tabs", "1 space", "braces")),
                Triple("Handle errors safely with?", "try / except", listOf("try / catch", "if / error", "guard")),
                Triple("Import a built-in module?", "import math", listOf("include math", "using math", "require math")),
                Triple("No-value placeholder keyword?", "None", listOf("null", "nil", "void"))
            )
        )
    )

    val geographyCourse: CourseData = CourseGenerator.buildQuizSubjectCourse(
        id = "geography",
        name = "Geography",
        subtitle = "Capitals, Oceans & Continents",
        flagCode = "GEO",
        accentColor = Color(0xFF00CD9C),
        topics = listOf(
            "World Capitals" to listOf(
                Triple("Capital of Japan?", "Tokyo", listOf("Kyoto", "Osaka", "Seoul")),
                Triple("Capital of France?", "Paris", listOf("Lyon", "Rome", "Berlin")),
                Triple("Capital of Brazil?", "Brasília", listOf("Rio", "São Paulo", "Lima")),
                Triple("Capital of Canada?", "Ottawa", listOf("Toronto", "Vancouver", "Montreal"))
            ),
            "Continents" to listOf(
                Triple("Largest continent by area?", "Asia", listOf("Africa", "Europe", "North America")),
                Triple("Continent of penguins & South Pole?", "Antarctica", listOf("Arctic", "Oceania", "Europe")),
                Triple("Smallest continent?", "Australia", listOf("Europe", "Antarctica", "South America")),
                Triple("How many continents on Earth?", "7", listOf("5", "6", "8"))
            ),
            "Oceans & Rivers" to listOf(
                Triple("Largest ocean on Earth?", "Pacific", listOf("Atlantic", "Indian", "Arctic")),
                Triple("Longest river in South America?", "Amazon", listOf("Nile", "Danube", "Yangtze")),
                Triple("Ocean between Europe & Americas?", "Atlantic", listOf("Pacific", "Indian", "Southern")),
                Triple("Deepest ocean trench?", "Mariana Trench", listOf("Tonga", "Java", "Puerto Rico"))
            ),
            "Mountains" to listOf(
                Triple("Highest mountain above sea level?", "Mount Everest", listOf("K2", "Kilimanjaro", "Alps")),
                Triple("Mountain range in South America?", "Andes", listOf("Rockies", "Himalayas", "Urals")),
                Triple("Highest peak in Africa?", "Kilimanjaro", listOf("Everest", "Atlas", "Elbrus")),
                Triple("Volcano famous near Naples?", "Mount Vesuvius", listOf("Fuji", "Etna", "Rainier"))
            ),
            "Landmarks" to listOf(
                Triple("Country with the Taj Mahal?", "India", listOf("Egypt", "Italy", "China")),
                Triple("Country with Machu Picchu?", "Peru", listOf("Mexico", "Chile", "Spain")),
                Triple("Country with the Pyramids of Giza?", "Egypt", listOf("Jordan", "Greece", "Morocco")),
                Triple("City of the Colosseum?", "Rome", listOf("Athens", "Milan", "Venice"))
            ),
            "Climate & Maps" to listOf(
                Triple("Imaginary line at 0° latitude?", "Equator", listOf("Prime Meridian", "Arctic Circle", "Tropic")),
                Triple("Compass direction opposite East?", "West", listOf("North", "South", "Northeast")),
                Triple("Largest hot desert on Earth?", "Sahara", listOf("Gobi", "Mojave", "Kalahari")),
                Triple("0° longitude line runs through?", "Greenwich", listOf("Paris", "Tokyo", "Cairo"))
            )
        )
    )

    val astronomyCourse: CourseData = CourseGenerator.buildQuizSubjectCourse(
        id = "astronomy",
        name = "Astronomy",
        subtitle = "Planets, Stars & Space",
        flagCode = "SPACE",
        accentColor = Color(0xFFA56EFF),
        topics = listOf(
            "Solar System" to listOf(
                Triple("Closest planet to the Sun?", "Mercury", listOf("Venus", "Mars", "Earth")),
                Triple("Largest planet in Solar System?", "Jupiter", listOf("Saturn", "Neptune", "Earth")),
                Triple("Planet known as the Red Planet?", "Mars", listOf("Venus", "Jupiter", "Mercury")),
                Triple("Planet famous for icy rings?", "Saturn", listOf("Uranus", "Mars", "Venus"))
            ),
            "Earth & Moon" to listOf(
                Triple("Time for Earth to orbit Sun?", "365 days", listOf("30 days", "24 hours", "7 days")),
                Triple("Causes ocean tides on Earth?", "The Moon", listOf("Mars", "Comets", "Clouds")),
                Triple("Phase when Moon is fully lit?", "Full Moon", listOf("New Moon", "Crescent", "Eclipse")),
                Triple("Shape of Earth's orbit?", "Ellipse", listOf("Square", "Triangle", "Line"))
            ),
            "Stars & Galaxies" to listOf(
                Triple("Name of our home galaxy?", "Milky Way", listOf("Andromeda", "Orion", "Polaris")),
                Triple("Closest star to Earth?", "The Sun", listOf("Sirius", "Polaris", "Vega")),
                Triple("Massive explosion of a dying star?", "Supernova", listOf("Meteor", "Nebula", "Orbit")),
                Triple("Cloud of gas where stars form?", "Nebula", listOf("Asteroid", "Comet", "Quasar"))
            ),
            "Space Travel" to listOf(
                Triple("First human on the Moon?", "Neil Armstrong", listOf("Yuri Gagarin", "Buzz Aldrin", "Carl Sagan")),
                Triple("Space telescope launched in 2021?", "James Webb", listOf("Hubble", "Kepler", "Voyager")),
                Triple("NASA rover exploring Mars?", "Perseverance", listOf("Apollo", "Orion", "Cassini")),
                Triple("Point of no return around black hole?", "Event Horizon", listOf("Orbit", "Corona", "Belt"))
            ),
            "Small Bodies" to listOf(
                Triple("Icy body with glowing tail?", "Comet", listOf("Asteroid", "Planet", "Star")),
                Triple("Rocky belt between Mars & Jupiter?", "Asteroid Belt", listOf("Ring System", "Oort Cloud", "Nebula")),
                Triple("Meteor that reaches Earth's ground?", "Meteorite", listOf("Comet", "Pulsar", "Flare")),
                Triple("Dwarf planet formerly 9th planet?", "Pluto", listOf("Ceres", "Titan", "Europa"))
            ),
            "Deep Space" to listOf(
                Triple("Nearest major spiral galaxy?", "Andromeda", listOf("Sombrero", "Whirlpool", "Orion")),
                Triple("Unit for distance light travels in 1 yr?", "Light-year", listOf("Parsec-hour", "Kilometer", "Knot")),
                Triple("Hottest planet in Solar System?", "Venus", listOf("Mercury", "Mars", "Jupiter")),
                Triple("Gravity pull where light can't escape?", "Black Hole", listOf("White Dwarf", "Comet", "Red Giant"))
            )
        )
    )

    val biologyCourse: CourseData = CourseGenerator.buildQuizSubjectCourse(
        id = "biology",
        name = "Biology",
        subtitle = "Cells, Body & Nature",
        flagCode = "BIO",
        accentColor = Color(0xFF58CC02),
        topics = listOf(
            "Cells" to listOf(
                Triple("Powerhouse of the cell?", "Mitochondria", listOf("Nucleus", "Ribosome", "Membrane")),
                Triple("Control center holding DNA?", "Nucleus", listOf("Vacuole", "Cell wall", "Cytoplasm")),
                Triple("Gives plants their green color?", "Chlorophyll", listOf("Hemoglobin", "Keratin", "Insulin")),
                Triple("Basic unit of all life?", "Cell", listOf("Atom", "Molecule", "Organ"))
            ),
            "Human Body" to listOf(
                Triple("Organ that pumps blood?", "Heart", listOf("Lungs", "Liver", "Brain")),
                Triple("Largest organ on the human body?", "Skin", listOf("Heart", "Brain", "Lungs")),
                Triple("Gas humans breathe IN to survive?", "Oxygen", listOf("Carbon Dioxide", "Helium", "Argon")),
                Triple("How many bones in adult human body?", "206", listOf("150", "256", "180"))
            ),
            "Animals & Nature" to listOf(
                Triple("Largest mammal on Earth?", "Blue Whale", listOf("Elephant", "Giraffe", "Hippo")),
                Triple("Bird that swims instead of flies?", "Penguin", listOf("Eagle", "Owl", "Hawk")),
                Triple("Process plants use to make food?", "Photosynthesis", listOf("Digestion", "Respiration", "Fermentation")),
                Triple("Animals that eat only plants?", "Herbivores", listOf("Carnivores", "Omnivores", "Decomposers"))
            ),
            "Genetics" to listOf(
                Triple("Molecule storing genetic code?", "DNA", listOf("ATP", "Water", "Glucose")),
                Triple("Shape of the DNA molecule?", "Double helix", listOf("Triple ring", "Flat sheet", "Pyramid")),
                Triple("Pairs with Adenine (A) in DNA?", "Thymine (T)", listOf("Cytosine (C)", "Guanine (G)", "Uracil (U)")),
                Triple("Passing traits from parents?", "Heredity", listOf("Gravity", "Osmosis", "Erosion"))
            ),
            "Ecosystems" to listOf(
                Triple("Role of fungi in nature?", "Decomposer", listOf("Producer", "Predator", "Pollinator")),
                Triple("Driest major land biome?", "Desert", listOf("Rainforest", "Tundra", "Savanna")),
                Triple("Home to coral reefs?", "Ocean", listOf("Desert", "Taiga", "Grassland")),
                Triple("Gas plants absorb from air?", "Carbon dioxide", listOf("Oxygen", "Neon", "Methane"))
            ),
            "Health" to listOf(
                Triple("Vitamin from sunlight?", "Vitamin D", listOf("Vitamin C", "Vitamin K", "Vitamin B12")),
                Triple("Cells fighting infections?", "White blood cells", listOf("Red blood cells", "Platelets", "Nerves")),
                Triple("Helps blood clot after a cut?", "Platelets", listOf("Plasma", "Sweat", "Saliva")),
                Triple("Liquid part of blood?", "Plasma", listOf("Marrow", "Bile", "Enamel"))
            )
        )
    )

    val historyCourse: CourseData = CourseGenerator.buildQuizSubjectCourse(
        id = "history",
        name = "History",
        subtitle = "Civilizations & Milestones",
        flagCode = "HIST",
        accentColor = Color(0xFFFFC800),
        topics = listOf(
            "Ancient World" to listOf(
                Triple("Built the Great Pyramids?", "Ancient Egypt", listOf("Rome", "Greece", "Maya")),
                Triple("City famous for democracy?", "Athens", listOf("Sparta", "Cairo", "Paris")),
                Triple("Writing on clay tablets?", "Cuneiform", listOf("Morse", "Binary", "Braille")),
                Triple("Famous ancient library city?", "Alexandria", listOf("London", "Tokyo", "Madrid"))
            ),
            "Empires" to listOf(
                Triple("Famous stone wall across China?", "Great Wall", listOf("Hadrian's Wall", "Berlin Wall", "Western Wall")),
                Triple("Language spoken in Ancient Rome?", "Latin", listOf("Greek", "Arabic", "German")),
                Triple("Inca citadel high in Peru?", "Machu Picchu", listOf("Petra", "Angkor", "Pompeii")),
                Triple("Explorer sailing west in 1492?", "Columbus", listOf("Magellan", "Cook", "Polo"))
            ),
            "Inventions" to listOf(
                Triple("Invented the printing press (Europe)?", "Gutenberg", listOf("Newton", "Edison", "Galileo")),
                Triple("Wright brothers flew first in?", "1903", listOf("1850", "1955", "1776")),
                Triple("Invented the telephone?", "Alexander Graham Bell", listOf("Tesla", "Einstein", "Darwin")),
                Triple("Ancient Chinese invention for direction?", "Compass", listOf("Telescope", "Radio", "Engine"))
            ),
            "Art & Science" to listOf(
                Triple("Painted the Mona Lisa?", "Leonardo da Vinci", listOf("Picasso", "Van Gogh", "Monet")),
                Triple("Period of rebirth in Europe?", "Renaissance", listOf("Ice Age", "Bronze Age", "Modern Era")),
                Triple("Scientist who explained gravity?", "Isaac Newton", listOf("Plato", "Curie", "Tesla")),
                Triple("First woman to win a Nobel Prize?", "Marie Curie", listOf("Ada Lovelace", "Rosalind", "Cleopatra"))
            ),
            "Modern Era" to listOf(
                Triple("First moon landing year?", "1969", listOf("1959", "1979", "1985")),
                Triple("Internet predecessor name?", "ARPANET", listOf("Wi-Fi", "Bluetooth", "Fiber")),
                Triple("World organization founded in 1945?", "United Nations", listOf("NATO", "EU", "ASEAN")),
                Triple("Fall of the Berlin Wall year?", "1989", listOf("1975", "1999", "1961"))
            ),
            "Wonders" to listOf(
                Triple("Rose-red rock city in Jordan?", "Petra", listOf("Giza", "Rome", "Delhi")),
                Triple("White marble tomb in Agra?", "Taj Mahal", listOf("Parthenon", "Louvre", "Kremlin")),
                Triple("Ancient amphitheater in Rome?", "Colosseum", listOf("Forum", "Acropolis", "Ziggurat")),
                Triple("Floating temple city of Cambodia?", "Angkor Wat", listOf("Chichen Itza", "Luxor", "Bagan"))
            )
        )
    )

    val logicCourse: CourseData = CourseGenerator.buildQuizSubjectCourse(
        id = "logic",
        name = "Logic & Brain",
        subtitle = "Patterns, Riddles & Puzzles",
        flagCode = "LOGIC",
        accentColor = Color(0xFFFF86D0),
        topics = listOf(
            "Number Patterns" to listOf(
                Triple("Next in 2, 4, 8, 16, ...?", "32", listOf("24", "30", "18")),
                Triple("Next in 1, 1, 2, 3, 5, 8, ...?", "13", listOf("11", "12", "15")),
                Triple("Next in 100, 90, 81, 73, ...?", "66", listOf("65", "64", "68")),
                Triple("Next square: 1, 4, 9, 16, ...?", "25", listOf("20", "24", "36"))
            ),
            "Deduction" to listOf(
                Triple("If all A are B, and all B are C:", "All A are C", listOf("No A are C", "Some C aren't B", "None")),
                Triple("Today is Tue. In 10 days it is:", "Friday", listOf("Thursday", "Saturday", "Sunday")),
                Triple("Which is heaviest: 1kg steel or feathers?", "Equal", listOf("Steel", "Feathers", "Depends")),
                Triple("A bat + ball = $1.10. Bat is $1 more. Ball?", "$0.05", listOf("$0.10", "$0.15", "$0.01"))
            ),
            "Word Riddles" to listOf(
                Triple("Has hands but cannot clap?", "A clock", listOf("A glove", "A tree", "A chair")),
                Triple("Gets wetter as it dries?", "A towel", listOf("Soap", "Ice", "Paper")),
                Triple("Has keys but opens no locks?", "A piano", listOf("A book", "A wallet", "A bell")),
                Triple("What has cities but no houses?", "A map", listOf("A phone", "A sky", "A boat"))
            ),
            "Binary & Bits" to listOf(
                Triple("Binary 101 in decimal?", "5", listOf("4", "6", "7")),
                Triple("Binary 1000 in decimal?", "8", listOf("4", "10", "16")),
                Triple("Bits in one byte?", "8", listOf("4", "16", "2")),
                Triple("Base of binary numbers?", "2", listOf("8", "10", "16"))
            ),
            "Probability" to listOf(
                Triple("Chance of heads on fair coin?", "50%", listOf("25%", "33%", "75%")),
                Triple("Rolling a 6 on a standard die?", "1/6", listOf("1/3", "1/2", "1/4")),
                Triple("Sum of probabilities of all outcomes?", "1 (100%)", listOf("0", "0.5", "2")),
                Triple("Drawing a red card from 52 deck?", "50%", listOf("25%", "10%", "75%"))
            ),
            "Visual Logic" to listOf(
                Triple("Sides on a hexagon?", "6", listOf("5", "7", "8")),
                Triple("Degrees inside any triangle?", "180°", listOf("90°", "360°", "270°")),
                Triple("Mirror flip of 'b' horizontally?", "d", listOf("p", "q", "b")),
                Triple("Faces on a standard cube?", "6", listOf("4", "8", "12"))
            )
        )
    )

    val aiBasicsCourse: CourseData = CourseGenerator.buildQuizSubjectCourse(
        id = "ai_basics",
        name = "AI & LLMs",
        subtitle = "Tokens, Prompts & Rival CHAD.GPT",
        flagCode = "AI",
        accentColor = Color(0xFFFF4B4B),
        topics = listOf(
            "LLM Fundamentals" to listOf(
                Triple("What do LLMs actually predict?", "Next token", listOf("Exact truth", "Human feelings", "Magic spells")),
                Triple("When an AI invents fake facts it is:", "Hallucinating", listOf("Compiling", "Upgrading", "Vibing")),
                Triple("Text pieces read by an AI are called:", "Tokens", listOf("Pixels", "Bytes only", "Prompts")),
                Triple("Numeric vectors for meaning are:", "Embeddings", listOf("Hashtags", "JPEGs", "Comments"))
            ),
            "Prompting Right" to listOf(
                Triple("Best way to reduce AI mistakes?", "Give clear context & verify", listOf("Type ALL CAPS", "Say 'trust me bro'", "Never read output")),
                Triple("Adding examples inside a prompt is:", "Few-shot prompting", listOf("Zero-bugs", "Overclocking", "Copy-paste")),
                Triple("Before shipping AI-written code:", "Run tests & review it", listOf("Push straight to prod", "Delete Git", "Blame intern")),
                Triple("Setting temperature to 0.0 makes:", "More deterministic output", listOf("Laptop colder", "AI smarter", "Faster Wi-Fi"))
            ),
            "RAG & Data" to listOf(
                Triple("RAG stands for:", "Retrieval-Augmented Generation", listOf("Random AI Guess", "Really Awesome GPU", "Read All Google")),
                Triple("Why use RAG instead of guessing?", "Ground answers in real docs", listOf("Looks cooler", "Avoids reading", "Skips testing")),
                Triple("Splitting training & test sets stops:", "Data leakage / overfitting", listOf("Fast builds", "Clean UI", "Good scores")),
                Triple("High accuracy on train, bad on test:", "Overfitting", listOf("AGI achieved", "GPU bug", "Perfect model"))
            ),
            "AI Safety" to listOf(
                Triple("Never paste into a public chatbot:", "API keys & passwords", listOf("Poetry", "Recipes", "Math problems")),
                Triple("Prompt injection attacks try to:", "Override system instructions", listOf("Download RAM", "Add emojis", "Fix typos")),
                Triple("Why measure bias in datasets?", "Prevent unfair predictions", listOf("Increase bill", "Slow down app", "Skip docs")),
                Triple("Best use of AI for learning:", "Explain concepts & practice", listOf("Copy every answer blindly", "Stop thinking", "Skip fundamentals"))
            ),
            "Classic ML" to listOf(
                Triple("Learning with labeled answers is:", "Supervised learning", listOf("Free-style learning", "Guesswork", "Manual mode")),
                Triple("Grouping unlabeled data is:", "Clustering", listOf("Deleting", "Printing", "Sorting ABC")),
                Triple("Algorithm finding shortest path:", "A* / Dijkstra", listOf("Ask ChatGPT", "Random walk", "Bubble print")),
                Triple("Simple linear model equation:", "y = mx + b", listOf("import agi", "while True:", "SELECT *"))
            ),
            "Agents & Tools" to listOf(
                Triple("What lets an LLM query live data?", "Tool / Function calling", listOf("Bigger font", "Dark mode", "More exclamation marks")),
                Triple("Structured output format for APIs:", "JSON schema", listOf("Vibes only", "Sticky note", "Voice memo")),
                Triple("Eval suites measure:", "Model quality systematically", listOf("Laptop stickers", "Twitter hype", "RAM color")),
                Triple("Smallest reliable fix for a typo:", "Edit the line yourself", listOf("Train a 70B model", "Ask 5 AIs", "Rewrite app"))
            )
        )
    )

    val webDevCourse: CourseData = CourseGenerator.buildQuizSubjectCourse(
        id = "web_dev",
        name = "Web Dev",
        subtitle = "HTML, CSS, JS & Modern UI",
        flagCode = "WEB",
        accentColor = Color(0xFFFF9600),
        topics = listOf(
            "HTML Basics" to listOf(
                Triple("Semantic tag for main navigation?", "<nav>", listOf("<div>", "<bold>", "<go>")),
                Triple("Attribute for image accessibility?", "alt", listOf("title2", "desc", "src2")),
                Triple("Tag for the biggest heading?", "<h1>", listOf("<head>", "<big>", "<top>")),
                Triple("Element for clicking to a URL?", "<a href>", listOf("<link-btn>", "<url>", "<jump>"))
            ),
            "CSS Layouts" to listOf(
                Triple("Modern 1D layout system?", "Flexbox", listOf("Tables", "Spacer GIFs", "Floats only")),
                Triple("Modern 2D grid layout system?", "CSS Grid", listOf("<br><br>", "Margin: 999px", "Frames")),
                Triple("Center item inside Flex container:", "justify/align-items: center", listOf("Ask ChatGPT 10x", "position: chaotic", "tab tab tab")),
                Triple("Media queries enable:", "Responsive screen sizes", listOf("Free RAM", "Faster SQL", "Dark passwords"))
            ),
            "JavaScript" to listOf(
                Triple("Strict equality operator in JS?", "===", listOf("=", "==", "eq")),
                Triple("Declare a block-scoped constant?", "const", listOf("var", "def", "fixed")),
                Triple("Parse JSON string into object?", "JSON.parse()", listOf("eval()", "JSON.read()", "parse.json()")),
                Triple("Non-blocking async result object?", "Promise", listOf("WaitBox", "Sleep()", "ThreadLock"))
            ),
            "APIs & HTTP" to listOf(
                Triple("HTTP status for 'Not Found'?", "404", listOf("200", "500", "301")),
                Triple("HTTP method to read data safely?", "GET", listOf("DELETE", "DROP", "PUSH")),
                Triple("HTTP status for 'OK / Success'?", "200", listOf("403", "502", "401")),
                Triple("Format most REST APIs return?", "JSON", listOf("BMP", "MP3", "PSD"))
            ),
            "Performance" to listOf(
                Triple("Lazy loading images helps:", "Faster initial page load", listOf("Blur text", "Break SEO", "Use more RAM")),
                Triple("Semantic HTML improves:", "Accessibility & SEO", listOf("Color contrast only", "Server CPU", "Battery drain")),
                Triple("Minifying JS reduces:", "Bundle download size", listOf("Bug count to 0", "Font size", "Screen brightness")),
                Triple("Debounce prevents:", "Too many rapid API calls", listOf("User typing", "CSS colors", "HTML tags"))
            ),
            "Browser Security" to listOf(
                Triple("Never insert untrusted HTML via:", "innerHTML", listOf("textContent", "createTextNode", "Safe templates")),
                Triple("Protocol that encrypts web traffic?", "HTTPS", listOf("HTTP", "FTP", "Telnet")),
                Triple("CORS controls:", "Cross-origin requests", listOf("Font pairing", "Mouse speed", "Icon color")),
                Triple("XSS attacks inject:", "Malicious scripts", listOf("Free Wi-Fi", "Big images", "Comments only"))
            )
        )
    )

    val cyberCourse: CourseData = CourseGenerator.buildQuizSubjectCourse(
        id = "cybersecurity",
        name = "Cybersecurity",
        subtitle = "Defend Apps & Beat Hackers",
        flagCode = "SEC",
        accentColor = Color(0xFF00CD9C),
        topics = listOf(
            "Passwords & Auth" to listOf(
                Triple("Best place to store passwords?", "Password manager", listOf("passwords.txt on Desktop", "Sticky note", "ChatGPT chat")),
                Triple("2FA / MFA protects you by:", "Requiring a second factor", listOf("Making font bold", "Hiding Wi-Fi", "Typing slower")),
                Triple("Should passwords be stored as:", "Salted hash (Argon2/bcrypt)", listOf("Plain text", "Base64", "Reversed string")),
                Triple("Strongest password choice?", "Long unique passphrase", listOf("123456", "password", "yourbirthday"))
            ),
            "Phishing" to listOf(
                Triple("Classic red flag in phishing email:", "Urgent threat + weird URL", listOf("Polite greeting", "Correct spelling", "Plain logo")),
                Triple("Before clicking a bank link:", "Check domain / go directly", listOf("Click immediately", "Forward to friends", "Reply password")),
                Triple("Fake SMS scam is called:", "Smishing", listOf("Sprinting", "Caching", "Linting")),
                Triple("Who should get your OTP code?", "Nobody else — ever!", listOf("Tech support DMs", "Random caller", "Pop-up window"))
            ),
            "Encryption" to listOf(
                Triple("Turning readable data to secret code:", "Encryption", listOf("Zipping", "Renaming", "Screenshot")),
                Triple("HTTPS relies on:", "TLS certificates", listOf("Bold text", "Incognito only", "Ad blockers")),
                Triple("Is Base64 real encryption?", "No — just encoding!", listOf("Yes, unbreakable", "Only on Mac", "Only in Python")),
                Triple("Symmetric vs Asymmetric uses:", "1 key vs public/private pair", listOf("0 keys vs 10 keys", "Same thing", "Wi-Fi vs USB"))
            ),
            "Network Defense" to listOf(
                Triple("A firewall mainly:", "Filters allowed network traffic", listOf("Cools the CPU", "Speeds up games", "Deletes photos")),
                Triple("VPN on public Wi-Fi does:", "Encrypts traffic in a tunnel", listOf("Makes you invincible", "Replaces antivirus", "Charges phone")),
                Triple("Least privilege means:", "Only give needed permissions", listOf("Everyone is Admin", "No logins", "Share root key")),
                Triple("Regular software updates fix:", "Known security vulnerabilities", listOf("Only wallpapers", "Wi-Fi names", "Screen cracks"))
            ),
            "App Security" to listOf(
                Triple("Stop SQL injection with:", "Parameterized queries", listOf("String concatenation", "Deleting WHERE", "Bigger server")),
                Triple("Where should API secrets live?", "Env vars / secret manager", listOf("Public GitHub README", "App source code", "Group chat")),
                Triple("Logging user passwords is:", "A serious security bug", listOf("Helpful debugging", "Required by HTTP", "Best practice")),
                Triple("Input validation checks:", "Untrusted data before use", listOf("Only dark mode", "Button colors", "Font names"))
            ),
            "Backups" to listOf(
                Triple("The 3-2-1 backup rule helps beat:", "Ransomware & hardware loss", listOf("Slow CSS", "Bad prompts", "Low FPS")),
                Triple("Best test for a backup:", "Practice restoring from it", listOf("Hope it works", "Never look at it", "Rename folder")),
                Triple("Ransomware demands payment to:", "Decrypt locked files", listOf("Upgrade OS", "Fix Wi-Fi", "Add stickers")),
                Triple("Zero-trust assumes:", "Always verify every request", listOf("Trust all LAN IPs", "Skip passwords", "No HTTPS"))
            )
        )
    )

    val linuxCourse: CourseData = CourseGenerator.buildQuizSubjectCourse(
        id = "linux_cli",
        name = "Linux & Git",
        subtitle = "Terminal, Branches & DevOps",
        flagCode = "CLI",
        accentColor = Color(0xFF9C55CC),
        topics = listOf(
            "Terminal Basics" to listOf(
                Triple("Show current directory path?", "pwd", listOf("whereami", "dir!", "show")),
                Triple("List files in current folder?", "ls", listOf("listall", "open", "peek")),
                Triple("Print text inside a file?", "cat file.txt", listOf("dog file.txt", "readit", "printfile")),
                Triple("Create a new directory?", "mkdir notes", listOf("newfolder", "md!", "adddir"))
            ),
            "Safe Commands" to listOf(
                Triple("Command that NEVER to run blindly:", "rm -rf /", listOf("ls -la", "pwd", "echo hi")),
                Triple("Check running disk space?", "df -h", listOf("space?", "size.exe", "ask_ai")),
                Triple("Search text inside files?", "grep", listOf("findtext()", "hunt", "seek")),
                Triple("Read a command's manual page?", "man ls", listOf("helpme!", "google ls", "pray ls"))
            ),
            "Git Essentials" to listOf(
                Triple("Check modified/staged files?", "git status", listOf("git look", "git check?", "git list")),
                Triple("Save staged changes permanently:", "git commit -m \"msg\"", listOf("git save", "git finish", "git done")),
                Triple("Upload commits to GitHub:", "git push", listOf("git upload", "git send", "git copy")),
                Triple("Download latest remote changes:", "git pull", listOf("git grab", "git sync!", "git load"))
            ),
            "Branches" to listOf(
                Triple("Why use feature branches?", "Isolate work without breaking main", listOf("Use more disk", "Avoid commits", "Confuse team")),
                Triple("Create & switch to new branch:", "git checkout -b feat", listOf("git new feat", "git fork feat", "git copy main")),
                Triple("Combine a branch into main:", "git merge", listOf("git glue", "git mash", "git paste")),
                Triple("Ignore secret .env files with:", ".gitignore", listOf(".hideenv", "README.md", "notes.txt"))
            ),
            "Permissions" to listOf(
                Triple("Change file permissions command?", "chmod", listOf("chkey", "lockit", "perm")),
                Triple("Run command as superuser?", "sudo", listOf("please", "admin!", "super")),
                Triple("Dangerous open-to-all permission:", "chmod 777", listOf("chmod 600", "chmod 644", "ls -l")),
                Triple("View hidden dotfiles in ls:", "ls -a", listOf("ls -h", "ls -big", "ls --secret"))
            ),
            "Pipes & Flow" to listOf(
                Triple("Send output of cmd1 into cmd2:", "| (pipe)", listOf("->", "&&!", "~~")),
                Triple("Save stdout overwriting a file:", ">", listOf("<<", "::", "==")),
                Triple("Run cmd2 only if cmd1 succeeds:", "&&", listOf("||", ";?", "=>")),
                Triple("Exit stuck terminal process:", "Ctrl + C", listOf("Alt + Cry", "Unplug PC", "Mash space"))
            )
        )
    )

    val courses: List<CourseData> = listOf(
        pythonCourse,
        aiBasicsCourse,
        webDevCourse,
        cyberCourse,
        linuxCourse,
        geographyCourse,
        astronomyCourse,
        biologyCourse,
        historyCourse,
        logicCourse
    )
}
