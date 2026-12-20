package com.example.data.content

import androidx.compose.ui.graphics.Color
import com.example.data.model.CourseData

/**
 * 5 tech courses × 6 topics × 12 strictly unique questions = 360 distinct tech concepts.
 * Every section generates 3 non-overlapping lesson stages (4 concepts each) + Chest + Trophy.
 */
object TechSubjectsBank {
    val pythonCourse: CourseData = CourseGenerator.buildQuizSubjectCourse(
        id = "python",
        name = "Python Coding",
        subtitle = "Variables, Loops, Functions & OOP",
        flagCode = "CODE",
        accentColor = Color(0xFF1CB0F6),
        topics = listOf(
            "Variables & Types" to listOf(
                Triple("Which prints text in Python?", "print()", listOf("echo()", "say()", "write()")),
                Triple("Type of 42 in Python?", "int", listOf("str", "float", "bool")),
                Triple("Type of \"Pengo\" in Python?", "str", listOf("int", "list", "dict")),
                Triple("Boolean true value in Python?", "True", listOf("true", "TRUE", "yes")),
                Triple("Type of 3.14 in Python?", "float", listOf("int", "decimal", "num")),
                Triple("Convert \"7\" into an integer?", "int(\"7\")", listOf("parse(\"7\")", "toInt(\"7\")", "num(\"7\")")),
                Triple("Check a variable's data type?", "type(x)", listOf("typeof(x)", "x.type()", "kind(x)")),
                Triple("Read text input from the user?", "input()", listOf("scan()", "read()", "prompt()")),
                Triple("Empty/no-value literal in Python?", "None", listOf("null", "nil", "void")),
                Triple("Mutable ordered collection type?", "list", listOf("tuple", "str", "frozenset")),
                Triple("Immutable ordered collection type?", "tuple", listOf("list", "dict", "set")),
                Triple("Collection of unique unordered items?", "set", listOf("list", "tuple", "range"))
            ),
            "Lists & Dicts" to listOf(
                Triple("First index of a Python list?", "0", listOf("1", "-1", "2")),
                Triple("How to get list length?", "len(x)", listOf("x.size()", "count(x)", "length(x)")),
                Triple("Add item to end of list?", "append()", listOf("push()", "insertEnd()", "add()")),
                Triple("Dictionary brackets symbol?", "{}", listOf("[]", "()", "<>")),
                Triple("Index for the last list item?", "-1", listOf("last", "0", "len")),
                Triple("Remove and return last list item?", "pop()", listOf("drop()", "shift()", "cut()")),
                Triple("Sort a list in place?", "lst.sort()", listOf("lst.order()", "sort.in(lst)", "lst.arrange()")),
                Triple("Safely look up a dict key?", "d.get(\"k\")", listOf("d.find(\"k\")", "d.safe(\"k\")", "d.lookup(\"k\")")),
                Triple("Get all key-value pairs of dict?", "d.items()", listOf("d.pairs()", "d.entries()", "d.all()")),
                Triple("Slice first 3 items of list a?", "a[:3]", listOf("a[1..3]", "a.take(3)", "a(0,3)")),
                Triple("Check if x exists in list a?", "x in a", listOf("a.has(x)", "contains(a, x)", "x inside a")),
                Triple("Create squares quickly from 0..4?", "[x*x for x in range(5)]", listOf("map(5, sq)", "list(0..4)^2", "for x: x*x"))
            ),
            "Loops & Logic" to listOf(
                Triple("Equality comparison operator?", "==", listOf("=", "===", "equals")),
                Triple("Keyword to repeat while true?", "while", listOf("loop", "repeat", "until")),
                Triple("Exit a loop early keyword?", "break", listOf("stop", "exit", "end")),
                Triple("Branch for another condition?", "elif", listOf("elseif", "else if", "otherwise")),
                Triple("Skip to next loop iteration?", "continue", listOf("skip", "next", "passon")),
                Triple("Do-nothing placeholder statement?", "pass", listOf("noop", "empty", "skip")),
                Triple("Not-equal comparison operator?", "!=", listOf("<>", "not=", "!==")),
                Triple("Generate integers 0, 1, 2?", "range(3)", listOf("nums(3)", "seq(0,3)", "list(3)")),
                Triple("Loop with both index and value?", "enumerate(a)", listOf("indexed(a)", "pairs(a)", "count(a)")),
                Triple("Iterate two lists together?", "zip(a, b)", listOf("pair(a, b)", "merge(a, b)", "join(a, b)")),
                Triple("Floor (integer) division operator?", "//", listOf("/", "div", "\\")),
                Triple("Remainder (modulo) operator?", "%", listOf("mod", "rem", "//"))
            ),
            "Functions & Scope" to listOf(
                Triple("Keyword to define a function?", "def", listOf("func", "function", "fn")),
                Triple("Send value back from function?", "return", listOf("yieldBack", "give", "send")),
                Triple("Comment symbol in Python?", "#", listOf("//", "--", "/*")),
                Triple("Exponent (power) operator?", "**", listOf("^", "pow", "^^")),
                Triple("One-line anonymous function?", "lambda", listOf("arrow", "anon", "inline")),
                Triple("Accept any number of positional args?", "*args", listOf("...args", "varargs", "&args")),
                Triple("Accept any number of keyword args?", "**kwargs", listOf("*kwargs", "named...", "dictArgs")),
                Triple("Pause function to yield values lazily?", "yield", listOf("pause", "emit", "stream")),
                Triple("Syntax to apply a decorator?", "@decorator", listOf("#decorator", "\$decorator", "~decorator")),
                Triple("Default value syntax for parameter?", "def f(x=1):", listOf("def f(x:=1):", "def f(x?:1):", "def f(x default 1):")),
                Triple("Call parent class method?", "super()", listOf("parent()", "base()", "up()")),
                Triple("Documentation string right under def?", "Docstring", listOf("MetaTag", "Header", "Footnote"))
            ),
            "Strings & Files" to listOf(
                Triple("Uppercase a string s?", "s.upper()", listOf("s.cap()", "upper(s)", "s.big()")),
                Triple("Split a string into words?", "s.split()", listOf("s.cut()", "s.break()", "s.divide()")),
                Triple("Prefix for formatted strings?", "f\"...\"", listOf("s\"...\"", "p\"...\"", "t\"...\"")),
                Triple("Join list with commas?", "','.join(lst)", listOf("lst.concat(',')", "merge(lst)", "glue(lst)")),
                Triple("Trim leading/trailing whitespace?", "s.strip()", listOf("s.trim()", "s.clean()", "s.cut()")),
                Triple("Replace \"a\" with \"b\" in string s?", "s.replace(\"a\",\"b\")", listOf("s.swap(\"a\",\"b\")", "s.sub(\"a\",\"b\")", "s.fix(\"a\",\"b\")")),
                Triple("Check if s begins with \"Py\"?", "s.startswith(\"Py\")", listOf("s.begins(\"Py\")", "s.prefix(\"Py\")", "s.lead(\"Py\")")),
                Triple("Reverse string s using slicing?", "s[::-1]", listOf("s.rev()", "reverse(s)", "s[-1:0]")),
                Triple("Auto-close files safely using?", "with open(...) as f:", listOf("auto open(...) f:", "safe open(...):", "try close(...):")),
                Triple("File mode for appending text?", "\"a\"", listOf("\"w\"", "\"r\"", "\"x\"")),
                Triple("Newline escape character?", "\\n", listOf("/n", "\\r", "\\t")),
                Triple("Tab escape character?", "\\t", listOf("\\s", "/t", "\\n"))
            ),
            "Clean Code & OOP" to listOf(
                Triple("Python indentation standard?", "4 spaces", listOf("2 tabs", "1 space", "braces")),
                Triple("Handle errors safely with?", "try / except", listOf("try / catch", "if / error", "guard")),
                Triple("Import a built-in module?", "import math", listOf("include math", "using math", "require math")),
                Triple("Constructor method inside a class?", "__init__", listOf("constructor", "new()", "create()")),
                Triple("First param of an instance method?", "self", listOf("this", "me", "inst")),
                Triple("Always run cleanup block?", "finally", listOf("always", "after", "cleanup")),
                Triple("Trigger an exception manually?", "raise", listOf("throw", "emit", "panic")),
                Triple("Create a lightweight data class?", "@dataclass", listOf("@struct", "@record", "@model")),
                Triple("Entry-point guard for scripts?", "if __name__ == \"__main__\":", listOf("def main() auto:", "start main:", "run __entry__:")),
                Triple("Format string for reading JSON?", "json.loads()", listOf("json.open()", "parse.json()", "load.str()")),
                Triple("Standard tool for isolated packages?", "venv", listOf("sandboxer", "pkgbox", "pycage")),
                Triple("Unit testing built-in module?", "unittest", listOf("pycheck", "testify", "assertlib"))
            )
        )
    )

    val aiBasicsCourse: CourseData = CourseGenerator.buildQuizSubjectCourse(
        id = "ai_basics",
        name = "AI & LLMs",
        subtitle = "Tokens, Prompts, RAG & Safety",
        flagCode = "AI",
        accentColor = Color(0xFFFF4B4B),
        topics = listOf(
            "LLM Fundamentals" to listOf(
                Triple("What do LLMs actually predict?", "Next token", listOf("Exact truth", "Human feelings", "Magic spells")),
                Triple("When an AI invents fake facts:", "Hallucinating", listOf("Compiling", "Upgrading", "Caching")),
                Triple("Text pieces read by an AI:", "Tokens", listOf("Pixels", "Bytes only", "Sprites")),
                Triple("Numeric vectors for meaning:", "Embeddings", listOf("Hashtags", "JPEGs", "Comments")),
                Triple("Architecture powering modern LLMs?", "Transformer", listOf("Bubble Sort", "SQL Table", "BIOS")),
                Triple("Mechanism weighing word relationships?", "Self-attention", listOf("Auto-scroll", "Compression", "Hashing")),
                Triple("Max tokens an LLM reads at once?", "Context window", listOf("Baud rate", "Frame rate", "Refresh rate")),
                Triple("Training phase teaching chat helpfulness?", "RLHF / fine-tuning", listOf("Defragging", "Zipping", "Booting")),
                Triple("Model processing text and images?", "Multimodal", listOf("Monolithic", "Single-bit", "Text-only")),
                Triple("Numbers adjusted during training?", "Parameters / weights", listOf("Bookmarks", "Pixels", "Tabs")),
                Triple("Rough size of 100 English tokens?", "~75 words", listOf("~750 words", "~10 words", "~1 word")),
                Triple("Why run LLMs on GPUs/TPUs?", "Massive parallel math", listOf("Better keyboards", "Louder fans", "Bigger icons"))
            ),
            "Prompting Right" to listOf(
                Triple("Best way to reduce AI mistakes?", "Clear context & verify", listOf("Type ALL CAPS", "Say 'trust me'", "Never read output")),
                Triple("Adding examples inside a prompt:", "Few-shot prompting", listOf("Zero-bugs", "Overclocking", "Copy-paste")),
                Triple("Before shipping AI-written code:", "Run tests & review it", listOf("Push to prod blind", "Delete Git", "Skip lint")),
                Triple("Temperature 0.0 produces:", "More deterministic output", listOf("Colder laptop", "Smarter AI", "Faster Wi-Fi")),
                Triple("Higher temperature (e.g. 1.0) adds:", "More creativity / variety", listOf("100% accuracy", "Less memory", "Shorter text")),
                Triple("Asking step-by-step reasoning is:", "Chain-of-thought", listOf("Looping", "Minifying", "Indexing")),
                Triple("Instruction setting AI role & rules?", "System prompt", listOf("Font rule", "CSS class", "BIOS flag")),
                Triple("No examples given in a prompt:", "Zero-shot prompting", listOf("Cold boot", "Empty query", "Hard reset")),
                Triple("Best way to parse AI output in code?", "Request strict JSON schema", listOf("Guess with regex", "Hope for prose", "Screenshot it")),
                Triple("Cut token cost on long chats by:", "Summarizing old context", listOf("Repeating everything", "Using emojis only", "Adding spaces")),
                Triple("When an answer sounds confident but wrong:", "Verify against primary sources", listOf("Trust confidence", "Ask the same prompt", "Ignore it")),
                Triple("Splitting huge task into small steps:", "Prompt decomposition", listOf("Token stuffing", "Blind dumping", "Overfitting"))
            ),
            "RAG & Data" to listOf(
                Triple("RAG stands for:", "Retrieval-Augmented Generation", listOf("Random AI Guess", "Really Awesome GPU", "Read All Graphs")),
                Triple("Why use RAG instead of guessing?", "Ground answers in real docs", listOf("Looks cooler", "Avoids reading", "Skips testing")),
                Triple("Splitting train & test sets stops:", "Data leakage / overfitting", listOf("Fast builds", "Clean UI", "Low latency")),
                Triple("High train score, poor test score:", "Overfitting", listOf("Perfect model", "GPU bug", "Underfitting")),
                Triple("Model too simple to learn patterns:", "Underfitting", listOf("Overfitting", "Zero-shot", "Alignment")),
                Triple("Database storing embeddings?", "Vector database", listOf("Image folder", "FTP server", "TXT log")),
                Triple("Similarity metric between vectors?", "Cosine similarity", listOf("Font kerning", "RGB diff", "Zip ratio")),
                Triple("Breaking big PDFs into small pieces:", "Chunking", listOf("Burning", "Cloning", "Spoofing")),
                Triple("Stale model knowledge cutoff fixed by:", "Live retrieval / search", listOf("Bigger font", "Dark mode", "Restarting")),
                Triple("Removing duplicates & errors in data:", "Data cleaning", listOf("Data mining", "Encoding", "Paging")),
                Triple("Set used to tune hyperparameters?", "Validation set", listOf("Public feed", "Trash bin", "README")),
                Triple("Updating a pretrained model on niche data:", "Fine-tuning", listOf("Renaming", "Caching", "Compiling"))
            ),
            "AI Safety" to listOf(
                Triple("Never paste into a public chatbot:", "API keys & passwords", listOf("Poetry", "Recipes", "Math problems")),
                Triple("Prompt injection tries to:", "Override system instructions", listOf("Download RAM", "Add emojis", "Fix typos")),
                Triple("Why measure bias in datasets?", "Prevent unfair predictions", listOf("Increase bill", "Slow down app", "Skip docs")),
                Triple("Best use of AI for learning:", "Explain concepts & practice", listOf("Copy blindly", "Stop thinking", "Skip basics")),
                Triple("Check outputs before executing tools:", "Human-in-the-loop", listOf("Blind auto-run", "Zero review", "Open root")),
                Triple("Checking personal data isn't memorized:", "Privacy / PII filtering", listOf("Color grading", "Font tuning", "SEO boost")),
                Triple("Marking AI-generated media clearly:", "Watermarking / disclosure", listOf("Minifying", "Sharding", "Polling")),
                Triple("Defensive testing for safety flaws:", "Red-teaming", listOf("White-boarding", "Git rebasing", "CSS flexing")),
                Triple("Filtering harmful outputs automatically:", "Guardrails", listOf("Cookies", "Scrollbars", "Tooltips")),
                Triple("Keeping track of prompt/model sources:", "Audit logging", listOf("Auto-delete", "Screen blur", "Tab hiding")),
                Triple("If model says 'I don't know':", "Honest abstention is good", listOf("Bug — force a guess", "Delete model", "Turn off safety")),
                Triple("Respecting creator licenses in datasets:", "Data provenance", listOf("Rate limiting", "Tokenization", "Shuffling"))
            ),
            "Classic ML" to listOf(
                Triple("Learning with labeled answers:", "Supervised learning", listOf("Free-style learning", "Guesswork", "Manual mode")),
                Triple("Grouping unlabeled data:", "Clustering", listOf("Deleting", "Printing", "Sorting ABC")),
                Triple("Shortest path graph algorithm?", "A* / Dijkstra", listOf("Random walk", "Bubble print", "Hash map")),
                Triple("Simple linear model equation?", "y = mx + b", listOf("while True:", "SELECT *", "import sys")),
                Triple("Predicting a continuous number:", "Regression", listOf("Classification", "Tokenizing", "Hashing")),
                Triple("Predicting a category (spam/ham):", "Classification", listOf("Regression", "Compressing", "Paging")),
                Triple("Tree-based ensemble algorithm?", "Random Forest", listOf("Linked List", "Stack", "Queue")),
                Triple("Learning by rewards & penalties:", "Reinforcement learning", listOf("Static typing", "Batch printing", "Copying")),
                Triple("Algorithm updating neural weights?", "Gradient descent", listOf("Merge sort", "Binary search", "DFS")),
                Triple("Error measure between pred & truth:", "Loss function", listOf("Cache hit", "Font weight", "Loop counter")),
                Triple("Computing weight gradients backwards:", "Backpropagation", listOf("Forwarding", "DNS lookup", "Forking")),
                Triple("Metric of true positives over predicted:", "Precision", listOf("Latency", "Throughput", "Bitrate"))
            ),
            "Agents & Tools" to listOf(
                Triple("Lets an LLM query live data:", "Tool / Function calling", listOf("Bigger font", "Dark mode", "Exclamation marks")),
                Triple("Structured output format for APIs:", "JSON schema", listOf("Vibes only", "Sticky note", "Voice memo")),
                Triple("Eval suites measure:", "Model quality systematically", listOf("Laptop stickers", "Social hype", "RAM color")),
                Triple("Smallest reliable fix for a typo:", "Edit the line yourself", listOf("Train a 70B model", "Ask 5 AIs", "Rewrite app")),
                Triple("Prevent runaway agent loops with:", "Step / budget limits", listOf("Infinite while", "No timeouts", "Auto-approve all")),
                Triple("Memory keeping recent chat turns:", "Short-term context", listOf("ROM chip", "DVD disk", "BIOS clock")),
                Triple("Standard error signal on API overload:", "HTTP 429 rate limit", listOf("HTTP 200 OK", "HTTP 301", "HTTP 204")),
                Triple("Running model locally on device:", "Edge / on-device inference", listOf("Cloud printing", "FTP upload", "Email relay")),
                Triple("Shrinking model weights to int8/int4:", "Quantization", listOf("Encryption", "Rasterization", "Tokenizing")),
                Triple("Streaming tokens as they generate:", "Lower perceived latency", listOf("Smaller model", "Free GPUs", "Zero cost")),
                Triple("Comparing two models fairly side-by-side:", "A/B evaluation", listOf("Guessing", "Color swap", "Renaming")),
                Triple("Caching repeated prompt prefixes:", "Prompt / KV caching", listOf("Disk wiping", "Tab closing", "Font caching"))
            )
        )
    )

    val webDevCourse: CourseData = CourseGenerator.buildQuizSubjectCourse(
        id = "web_dev",
        name = "Web Dev",
        subtitle = "HTML, CSS, JS, APIs & Security",
        flagCode = "WEB",
        accentColor = Color(0xFFFF9600),
        topics = listOf(
            "HTML Basics" to listOf(
                Triple("Semantic tag for main navigation?", "<nav>", listOf("<div>", "<bold>", "<go>")),
                Triple("Attribute for image accessibility?", "alt", listOf("title2", "desc", "src2")),
                Triple("Tag for the biggest heading?", "<h1>", listOf("<head>", "<big>", "<top>")),
                Triple("Element for clicking to a URL?", "<a href>", listOf("<link-btn>", "<url>", "<jump>")),
                Triple("Semantic tag for main page content?", "<main>", listOf("<body2>", "<center>", "<box>")),
                Triple("Tag for self-contained blog post?", "<article>", listOf("<text>", "<card>", "<para>")),
                Triple("Input type for hidden password text?", "type=\"password\"", listOf("type=\"secret\"", "type=\"hide\"", "type=\"pin\"")),
                Triple("Connects a <label> to an <input>?", "for=\"id\"", listOf("to=\"id\"", "link=\"id\"", "bind=\"id\"")),
                Triple("Document type declaration at top?", "<!DOCTYPE html>", listOf("<html5>", "<doctype>", "<header>")),
                Triple("Tag for unordered bulleted list?", "<ul>", listOf("<ol>", "<bl>", "<list>")),
                Triple("Semantic bottom-of-page region?", "<footer>", listOf("<bottom>", "<end>", "<base>")),
                Triple("Tag for tabular data rows?", "<tr>", listOf("<row>", "<line>", "<tbl>"))
            ),
            "CSS Layouts" to listOf(
                Triple("Modern 1D layout system?", "Flexbox", listOf("Tables", "Spacer GIFs", "Frames")),
                Triple("Modern 2D grid layout system?", "CSS Grid", listOf("<br><br>", "Margin: 999px", "Frames")),
                Triple("Center item inside Flex container:", "justify/align-items: center", listOf("position: chaotic", "float: center", "tab tab tab")),
                Triple("Media queries enable:", "Responsive screen sizes", listOf("Free RAM", "Faster SQL", "Dark passwords")),
                Triple("Space INSIDE an element's border:", "padding", listOf("margin", "gap", "outline")),
                Triple("Space OUTSIDE an element's border:", "margin", listOf("padding", "indent", "inset")),
                Triple("Include padding inside declared width?", "box-sizing: border-box", listOf("display: compact", "width: lock", "flex: tight")),
                Triple("Unit relative to root font size?", "rem", listOf("px", "pt", "cm")),
                Triple("Reusable CSS variable syntax?", "--primary: #0af;", listOf("\$primary: #0af;", "@primary: #0af;", "var primary;")),
                Triple("Layer overlapping positioned elements:", "z-index", listOf("depth", "layer", "stack-order")),
                Triple("Unit equal to 1% viewport height?", "1vh", listOf("1vw", "1em", "1px")),
                Triple("Keep header pinned while scrolling:", "position: sticky", listOf("float: top", "display: pin", "align: stay"))
            ),
            "JavaScript" to listOf(
                Triple("Strict equality operator in JS?", "===", listOf("=", "==", "eq")),
                Triple("Declare a block-scoped constant?", "const", listOf("var", "def", "fixed")),
                Triple("Parse JSON string into object?", "JSON.parse()", listOf("eval()", "JSON.read()", "parse.json()")),
                Triple("Non-blocking async result object?", "Promise", listOf("WaitBox", "Sleep()", "ThreadLock")),
                Triple("Transform each array item into new array:", "arr.map()", listOf("arr.edit()", "arr.change()", "arr.swap()")),
                Triple("Keep items matching a condition:", "arr.filter()", listOf("arr.pick()", "arr.drop()", "arr.only()")),
                Triple("Combine array into a single value:", "arr.reduce()", listOf("arr.sum()", "arr.pack()", "arr.foldAll()")),
                Triple("Keyword pausing inside async function?", "await", listOf("wait", "hold", "yieldNow")),
                Triple("Optional property access avoiding crash?", "user?.name", listOf("user!name", "user??name", "user:name")),
                Triple("Nullish coalescing fallback operator?", "??", listOf("|||", "?!", "::")),
                Triple("Copy object properties cleanly?", "{ ...obj }", listOf("copy(obj)", "clone:obj", "[*obj]")),
                Triple("Listen for clicks on an element:", "addEventListener()", listOf("onTapListen()", "watchClick()", "hookEvent()"))
            ),
            "APIs & HTTP" to listOf(
                Triple("HTTP status for 'Not Found'?", "404", listOf("200", "500", "301")),
                Triple("HTTP method to read data safely?", "GET", listOf("DELETE", "DROP", "PUSH")),
                Triple("HTTP status for 'OK / Success'?", "200", listOf("403", "502", "401")),
                Triple("Format most REST APIs return?", "JSON", listOf("BMP", "MP3", "PSD")),
                Triple("HTTP method to create a resource?", "POST", listOf("GET", "HEAD", "OPTIONS")),
                Triple("HTTP status for 'Created'?", "201", listOf("204", "400", "404")),
                Triple("HTTP status for 'Unauthorized'?", "401", listOf("200", "304", "500")),
                Triple("HTTP status for server crash?", "500", listOf("200", "302", "404")),
                Triple("HTTP status for permanent redirect?", "301", listOf("403", "201", "503")),
                Triple("Header naming content format sent:", "Content-Type", listOf("File-Ext", "Body-Kind", "Mime-Mode")),
                Triple("HTTP method to delete a resource?", "DELETE", listOf("GET", "HEAD", "PATCH")),
                Triple("HTTP status for 'Forbidden'?", "403", listOf("201", "301", "100"))
            ),
            "Performance" to listOf(
                Triple("Lazy loading images helps:", "Faster initial page load", listOf("Blur text", "Break SEO", "More RAM")),
                Triple("Semantic HTML improves:", "Accessibility & SEO", listOf("Only color", "Server CPU", "Battery drain")),
                Triple("Minifying JS reduces:", "Bundle download size", listOf("Bugs to zero", "Font size", "Brightness")),
                Triple("Debounce prevents:", "Too many rapid API calls", listOf("User typing", "CSS colors", "HTML tags")),
                Triple("Browser stores static files via:", "HTTP caching", listOf("Cookies only", "Local video", "DOM nodes")),
                Triple("CDN speeds up websites by:", "Serving from nearby edges", listOf("Removing CSS", "Blocking mobile", "Zipping DNS")),
                Triple("Set image width/height to avoid:", "Layout shift (CLS)", listOf("Dark mode", "HTTPS errors", "Font load")),
                Triple("Load modern compressed image format:", "WebP / AVIF", listOf("BMP", "TIFF", "RAW")),
                Triple("Split JS so pages load only needed code:", "Code splitting", listOf("Global pooling", "Inline dump", "Copy-pasting")),
                Triple("Defer script tag prevents:", "Render blocking", listOf("Syntax errors", "404s", "CORS")),
                Triple("Virtualizing huge lists renders:", "Only visible rows", listOf("10,000 DOM nodes", "Images only", "Static PNGs")),
                Triple("Measure web speed & vitals with:", "Lighthouse", listOf("Notepad", "Paint", "Ping"))
            ),
            "Browser Security" to listOf(
                Triple("Never insert untrusted HTML via:", "innerHTML", listOf("textContent", "createTextNode", "Safe templates")),
                Triple("Protocol encrypting web traffic?", "HTTPS", listOf("HTTP", "FTP", "Telnet")),
                Triple("CORS controls:", "Cross-origin requests", listOf("Font pairing", "Mouse speed", "Icon color")),
                Triple("XSS attacks inject:", "Malicious scripts", listOf("Free Wi-Fi", "Big images", "Comments only")),
                Triple("Cookie flag blocking JS access?", "HttpOnly", listOf("Public", "Visible", "OpenJS")),
                Triple("Cookie flag requiring HTTPS only?", "Secure", listOf("Fast", "Tiny", "Static")),
                Triple("Defend CSRF attacks using:", "SameSite cookies / tokens", listOf("Inline styles", "Console logs", "Bigger fonts")),
                Triple("Header restricting script sources:", "CSP", listOf("GIF", "RGB", "SVG")),
                Triple("Never store JWT secrets in:", "Public frontend code", listOf("Server env", "Vault", "KMS")),
                Triple("Prevent clickjacking iframes with:", "frame-ancestors / X-Frame", listOf("padding: 0", "z-index: 9", "opacity: 1")),
                Triple("Verify external CDN script integrity:", "SRI hash", listOf("Auto-reload", "Bold tag", "Favicon")),
                Triple("Best way to handle untrusted URLs?", "Validate scheme (https://)", listOf("Allow javascript:", "Ignore scheme", "Auto-open"))
            )
        )
    )

    val cyberCourse: CourseData = CourseGenerator.buildQuizSubjectCourse(
        id = "cybersecurity",
        name = "Cybersecurity",
        subtitle = "Defend Apps, Crypto & Networks",
        flagCode = "SEC",
        accentColor = Color(0xFF00CD9C),
        topics = listOf(
            "Passwords & Auth" to listOf(
                Triple("Best place to store passwords?", "Password manager", listOf("Desktop txt file", "Sticky note", "Chat window")),
                Triple("2FA / MFA protects you by:", "Requiring a second factor", listOf("Bold font", "Hiding Wi-Fi", "Typing slower")),
                Triple("Store passwords on servers as:", "Salted hash (Argon2/bcrypt)", listOf("Plain text", "Base64", "Reversed string")),
                Triple("Strongest password choice?", "Long unique passphrase", listOf("123456", "password", "yourbirthday")),
                Triple("Phishing-resistant modern login?", "Passkeys / WebAuthn", listOf("SMS PIN only", "Shared password", "Email link")),
                Triple("Random string added before hashing?", "Salt", listOf("Pepperoni", "Mask", "Tag")),
                Triple("Guessing passwords via common words:", "Dictionary attack", listOf("Packet loss", "Boot loop", "Caching")),
                Triple("Stop rapid login guesses with:", "Rate limiting / lockout", listOf("Bigger buttons", "Dark mode", "Auto-login")),
                Triple("Credential stuffing exploits:", "Reused passwords", listOf("Strong passphrases", "Hardware keys", "VPNs")),
                Triple("OAuth lets apps access data without:", "Sharing your password", listOf("Internet", "HTTPS", "Tokens")),
                Triple("Standard token format for sessions:", "Opaque token / short JWT", listOf("Raw password", "Username only", "IP address")),
                Triple("First step if account is breached:", "Rotate password & revoke sessions", listOf("Ignore it", "Delete app", "Post screenshot"))
            ),
            "Phishing & Social" to listOf(
                Triple("Classic red flag in phishing email:", "Urgent threat + weird URL", listOf("Polite greeting", "Correct spelling", "Plain logo")),
                Triple("Before clicking a bank link:", "Check domain / go directly", listOf("Click fast", "Forward to friends", "Reply password")),
                Triple("Fake SMS scam is called:", "Smishing", listOf("Sprinting", "Caching", "Linting")),
                Triple("Who should get your OTP code?", "Nobody else — ever!", listOf("Support DMs", "Random caller", "Pop-up window")),
                Triple("Fake phone call scam is called:", "Vishing", listOf("Paging", "Pinging", "Bridging")),
                Triple("Targeted phishing at one exec:", "Spear phishing / whaling", listOf("Spamming", "Cloning", "Polling")),
                Triple("Lookalike domain attack (paypa1.com):", "Typosquatting", listOf("Port forwarding", "Shadowing", "Tunneling")),
                Triple("Check real link destination by:", "Hovering to inspect URL", listOf("Clicking once", "Trusting button text", "Checking font")),
                Triple("Fake IT support asking to install app:", "Social engineering", listOf("Load balancing", "Patch Tuesday", "DevOps")),
                Triple("Unexpected MFA push approval prompt:", "Deny & change password", listOf("Approve quickly", "Mute phone", "Share code")),
                Triple("Best check for weird payment request:", "Verify via second known channel", listOf("Reply to email", "Pay small test", "Wire fast")),
                Triple("USB drive found in parking lot:", "Never plug into a computer", listOf("Check photos", "Scan at work", "Format quickly"))
            ),
            "Encryption" to listOf(
                Triple("Turning readable data to secret code:", "Encryption", listOf("Zipping", "Renaming", "Screenshot")),
                Triple("HTTPS relies on:", "TLS certificates", listOf("Bold text", "Incognito only", "Ad blockers")),
                Triple("Is Base64 real encryption?", "No — just encoding!", listOf("Yes, unbreakable", "Only on Mac", "Only in Python")),
                Triple("Symmetric vs Asymmetric uses:", "1 key vs public/private pair", listOf("0 vs 10 keys", "Same thing", "Wi-Fi vs USB")),
                Triple("Modern symmetric cipher standard?", "AES-256", listOf("ROT13", "DES-56", "Morse")),
                Triple("Hash property: can you reverse SHA-256?", "No — it's one-way", listOf("Yes, with Base64", "Yes, with zip", "Always")),
                Triple("End-to-end encryption means:", "Only sender & recipient decrypt", listOf("Server reads all", "Wi-Fi encrypts only", "No passwords")),
                Triple("Digital signature proves:", "Authenticity & integrity", listOf("Small file size", "Fast download", "Color depth")),
                Triple("Deprecated unsafe hash algorithm?", "MD5 / SHA-1", listOf("SHA-256", "Argon2id", "BLAKE3")),
                Triple("Key kept strictly secret in asymmetric:", "Private key", listOf("Public key", "Domain name", "Avatar URL")),
                Triple("Protect data sitting on a lost laptop:", "Full-disk encryption", listOf("Dark wallpaper", "Screen saver", "Renaming files")),
                Triple("Check downloaded file wasn't tampered:", "Verify SHA-256 checksum", listOf("Check filename", "Check date", "Check icon"))
            ),
            "Network Defense" to listOf(
                Triple("A firewall mainly:", "Filters allowed network traffic", listOf("Cools CPU", "Speeds games", "Deletes photos")),
                Triple("VPN on public Wi-Fi does:", "Encrypts traffic in a tunnel", listOf("Replaces antivirus", "Stops phishing", "Charges phone")),
                Triple("Least privilege means:", "Only give needed permissions", listOf("Everyone is Admin", "No logins", "Share root key")),
                Triple("Regular software updates fix:", "Known security vulnerabilities", listOf("Only wallpapers", "Wi-Fi names", "Screen cracks")),
                Triple("Flooding server with traffic attack:", "DDoS", listOf("SQLi", "XSS", "ARP")),
                Triple("Hidden doorway listening on network:", "Open port", listOf("Bookmark", "Cache", "Pixel")),
                Triple("Split office & guest Wi-Fi devices:", "Network segmentation", listOf("Screen mirroring", "Auto-join", "Open DHCP")),
                Triple("Monitoring alerts for break-in behavior:", "IDS / SIEM", listOf("CSS grid", "Markdown", "PDF reader")),
                Triple("Intercepting traffic between two peers:", "Man-in-the-middle (MITM)", listOf("Cold boot", "Hot reload", "Deadlock")),
                Triple("Block ads & malicious domains at DNS:", "DNS filtering", listOf("Font swapping", "Tab muting", "Zipping")),
                Triple("Protocol securing remote SSH shells?", "SSH (port 22)", listOf("Telnet (port 23)", "HTTP (port 80)", "FTP (port 21)")),
                Triple("Home Wi-Fi encryption standard to pick:", "WPA3 (or WPA2)", listOf("WEP", "Open", "None"))
            ),
            "App Security" to listOf(
                Triple("Stop SQL injection with:", "Parameterized queries", listOf("String concat", "Deleting WHERE", "Bigger server")),
                Triple("Where should API secrets live?", "Env vars / secret manager", listOf("GitHub README", "Source code", "Group chat")),
                Triple("Logging user passwords is:", "A serious security bug", listOf("Helpful debug", "Required by HTTP", "Best practice")),
                Triple("Input validation checks:", "Untrusted data before use", listOf("Dark mode", "Button colors", "Font names")),
                Triple("Check user may edit resource #42:", "Authorization (IDOR defense)", listOf("CSS hiding", "Client flag", "URL obfuscation")),
                Triple("Stop path traversal (../../etc):", "Sanitize & restrict base dir", listOf("Allow any string", "Hide button", "Rename folder")),
                Triple("Run untrusted code safely inside:", "Isolated sandbox", listOf("Root shell", "Main DB", "Home folder")),
                Triple("Keep third-party libraries safe via:", "Dependency audits & updates", listOf("Never updating", "Copying random code", "Deleting lockfile")),
                Triple("Hide internal stack traces from users:", "Generic error messages", listOf("Full DB dump", "Env dump", "Source leak")),
                Triple("Protect against brute-force bots:", "Rate limiting & CAPTCHA", listOf("Larger logo", "More colors", "Audio autoplay")),
                Triple("Never deserialize untrusted data with:", "Unsafe pickle / eval", listOf("JSON schema", "Typed DTO", "Allowlist")),
                Triple("Enforce security headers automatically:", "HSTS & CSP", listOf("Blink tag", "GIF banner", "Pop-ups"))
            ),
            "Backups & Recovery" to listOf(
                Triple("3-2-1 backup rule helps beat:", "Ransomware & hardware loss", listOf("Slow CSS", "Bad prompts", "Low FPS")),
                Triple("Best test for a backup:", "Practice restoring from it", listOf("Hope it works", "Never check it", "Rename folder")),
                Triple("Ransomware demands payment to:", "Decrypt locked files", listOf("Upgrade OS", "Fix Wi-Fi", "Add stickers")),
                Triple("Zero-trust assumes:", "Always verify every request", listOf("Trust all LAN IPs", "Skip passwords", "No HTTPS")),
                Triple("Offline disconnected backup is called:", "Air-gapped / cold backup", listOf("Public link", "Shared drive", "Desktop copy")),
                Triple("Max acceptable data loss window:", "RPO", listOf("FPS", "DPI", "CSS")),
                Triple("Target time to restore service:", "RTO", listOf("RGB", "SVG", "RAM")),
                Triple("First step in incident response:", "Contain the threat", listOf("Delete logs", "Ignore alerts", "Tweet it")),
                Triple("Preserve logs after a breach for:", "Forensic investigation", listOf("Decoration", "Disk warming", "Benchmarks")),
                Triple("Write-once immutable backups stop:", "Attackers deleting backups", listOf("Typos", "Spam", "Slow Wi-Fi")),
                Triple("Documented emergency recovery plan:", "Runbook / playbook", listOf("Mood board", "Wishlist", "Newsletter")),
                Triple("Smallest copy of changes since last full:", "Incremental backup", listOf("Manual paste", "Screenshot", "Email zip"))
            )
        )
    )

    val linuxCourse: CourseData = CourseGenerator.buildQuizSubjectCourse(
        id = "linux_cli",
        name = "Linux & Git",
        subtitle = "Terminal, Branches, Pipes & DevOps",
        flagCode = "CLI",
        accentColor = Color(0xFF9C55CC),
        topics = listOf(
            "Terminal Basics" to listOf(
                Triple("Show current directory path?", "pwd", listOf("whereami", "dir!", "show")),
                Triple("List files in current folder?", "ls", listOf("listall", "open", "peek")),
                Triple("Print text inside a file?", "cat file.txt", listOf("dog file.txt", "readit", "printfile")),
                Triple("Create a new directory?", "mkdir notes", listOf("newfolder", "md!", "adddir")),
                Triple("Move up one parent directory?", "cd ..", listOf("cd up", "back", "cd /")),
                Triple("Create an empty file quickly?", "touch a.txt", listOf("make a.txt", "new a.txt", "blank a.txt")),
                Triple("Copy file a to b?", "cp a b", listOf("copy a b", "dup a b", "clone a b")),
                Triple("Move or rename a file?", "mv a b", listOf("ren a b", "shift a b", "name a b")),
                Triple("Create text output in terminal?", "echo \"hi\"", listOf("say \"hi\"", "log \"hi\"", "tell \"hi\"")),
                Triple("Clear the terminal screen?", "clear", listOf("wipe", "blank", "fresh")),
                Triple("Show first 10 lines of a file?", "head file.txt", listOf("top10 file.txt", "start file.txt", "first file.txt")),
                Triple("Show last 10 lines of a file?", "tail file.txt", listOf("end file.txt", "bottom file.txt", "last file.txt"))
            ),
            "Safe Commands" to listOf(
                Triple("Command NEVER to run blindly:", "rm -rf /", listOf("ls -la", "pwd", "echo hi")),
                Triple("Check available disk space?", "df -h", listOf("space?", "size.exe", "diskall")),
                Triple("Search text inside files?", "grep", listOf("findtext()", "hunt", "seek")),
                Triple("Read a command's manual page?", "man ls", listOf("helpme!", "docs ls", "ask ls")),
                Triple("Locate files by name in a folder?", "find . -name \"*.kt\"", listOf("scan *.kt", "where *.kt", "hunt *.kt")),
                Triple("Watch a log file live as it grows?", "tail -f app.log", listOf("cat -live app.log", "watch app.log", "poll app.log")),
                Triple("Check folder disk usage?", "du -sh *", listOf("ls -disk", "size -all", "cap *")),
                Triple("View running processes live?", "top / htop", listOf("procs!", "runlist", "active")),
                Triple("Stop a stubborn process by PID?", "kill <pid>", listOf("end <pid>", "halt <pid>", "drop <pid>")),
                Triple("Count lines/words/bytes in file?", "wc -l file", listOf("len file", "lines file", "count file")),
                Triple("Compare two text files line by line?", "diff a b", listOf("same a b", "cmpstr a b", "check a b")),
                Triple("Show path of an installed command?", "which git", listOf("whereis?", "loc git", "findbin git"))
            ),
            "Git Essentials" to listOf(
                Triple("Check modified & staged files?", "git status", listOf("git look", "git check?", "git list")),
                Triple("Save staged changes permanently:", "git commit -m \"msg\"", listOf("git save", "git finish", "git done")),
                Triple("Upload commits to GitHub:", "git push", listOf("git upload", "git send", "git copy")),
                Triple("Download latest remote changes:", "git pull", listOf("git grab", "git sync!", "git load")),
                Triple("Start a new Git repo locally?", "git init", listOf("git start", "git create", "git boot")),
                Triple("Copy a remote repo locally?", "git clone <url>", listOf("git download", "git get", "git fetch-all")),
                Triple("Stage a file for next commit?", "git add app.kt", listOf("git stage app.kt", "git mark app.kt", "git pick app.kt")),
                Triple("View compact commit history?", "git log --oneline", listOf("git hist", "git past", "git list")),
                Triple("See unstaged edits line by line?", "git diff", listOf("git changes", "git view", "git compare")),
                Triple("Temporarily save dirty work?", "git stash", listOf("git hide", "git pocket", "git freeze")),
                Triple("Safely undo a pushed commit?", "git revert <sha>", listOf("git erase", "git wipe", "git delete")),
                Triple("Discard edits to one file?", "git restore file", listOf("git undo file", "git drop file", "git blank file"))
            ),
            "Branches & Team" to listOf(
                Triple("Why use feature branches?", "Isolate work off main", listOf("Use more disk", "Avoid commits", "Confuse team")),
                Triple("Create & switch to new branch:", "git switch -c feat", listOf("git new feat", "git fork feat", "git copy main")),
                Triple("Combine a branch into main:", "git merge", listOf("git glue", "git mash", "git paste")),
                Triple("Ignore secret .env files with:", ".gitignore", listOf(".hideenv", "README.md", "notes.txt")),
                Triple("List all local branches?", "git branch", listOf("git list-b", "git trees", "git forks")),
                Triple("Replay commits onto updated main?", "git rebase main", listOf("git stack main", "git glue main", "git move main")),
                Triple("Review code before merging:", "Pull Request (PR)", listOf("Direct push", "Zip email", "Chat screenshot")),
                Triple("Grab just one commit onto branch?", "git cherry-pick <sha>", listOf("git pluck", "git grab-one", "git borrow")),
                Triple("Two people edit same line creates:", "Merge conflict", listOf("Hard crash", "Virus", "Rebase lock")),
                Triple("List configured remote URLs?", "git remote -v", listOf("git urls", "git servers", "git origins")),
                Triple("Label a release version commit?", "git tag v1.0", listOf("git stamp v1.0", "git name v1.0", "git pin v1.0")),
                Triple("Fetch remote updates without merging?", "git fetch", listOf("git peek", "git look-remote", "git check"))
            ),
            "Permissions & SSH" to listOf(
                Triple("Change file permissions command?", "chmod", listOf("chkey", "lockit", "perm")),
                Triple("Run command as superuser?", "sudo", listOf("please", "admin!", "super")),
                Triple("Dangerously open-to-all mode:", "chmod 777", listOf("chmod 600", "chmod 644", "ls -l")),
                Triple("View hidden dotfiles in ls:", "ls -a", listOf("ls -h", "ls -big", "ls --secret")),
                Triple("Change file owner & group?", "chown", listOf("chuser", "setowner", "give")),
                Triple("Make script runnable by owner?", "chmod +x run.sh", listOf("chmod +r run.sh", "chmod +go run.sh", "run run.sh")),
                Triple("Private SSH key permission mode:", "chmod 600", listOf("chmod 777", "chmod 666", "chmod 000")),
                Triple("Show detailed permissions & sizes?", "ls -lh", listOf("ls -d", "ls -v", "ls -p")),
                Triple("Print currently logged-in username?", "whoami", listOf("myname", "user?", "idname")),
                Triple("Connect securely to remote server?", "ssh user@host", listOf("telnet host", "ftp host", "ping host")),
                Triple("Copy files securely over SSH?", "scp file user@host:", listOf("cp -net", "send file", "mail file")),
                Triple("Create an SSH key pair?", "ssh-keygen", listOf("makekey", "genlock", "newssh"))
            ),
            "Pipes & Automation" to listOf(
                Triple("Send output of cmd1 into cmd2:", "| (pipe)", listOf("->", "&&!", "~~")),
                Triple("Overwrite a file with stdout:", ">", listOf("<<", "::", "==")),
                Triple("Run cmd2 only if cmd1 succeeds:", "&&", listOf("||", ";?", "=>")),
                Triple("Exit stuck terminal process:", "Ctrl + C", listOf("Alt + Cry", "Unplug PC", "Mash space")),
                Triple("Append stdout without overwriting:", ">>", listOf(">", "<<", "<>")),
                Triple("Run cmd2 only if cmd1 FAILS:", "||", listOf("&&", "::", "->")),
                Triple("First line declaring shell interpreter:", "#!/bin/bash", listOf("//bash", "#shell:", "@bash")),
                Triple("Print an environment variable:", "echo \$PATH", listOf("print PATH", "show %PATH", "var PATH")),
                Triple("Make a tar.gz compressed archive?", "tar -czf a.tar.gz dir", listOf("zip -tar dir", "pack dir", "bundle dir")),
                Triple("Fetch a URL from terminal?", "curl https://...", listOf("grab https://...", "openweb", "fetchurl")),
                Triple("Schedule recurring Linux tasks:", "cron", listOf("loopd", "tick", "agenda")),
                Triple("Jump to start of typed command line:", "Ctrl + A", listOf("Ctrl + Q", "Shift + 1", "Alt + L"))
            )
        )
    )

    val courses: List<CourseData> = listOf(
        pythonCourse,
        aiBasicsCourse,
        webDevCourse,
        cyberCourse,
        linuxCourse
    )
}
