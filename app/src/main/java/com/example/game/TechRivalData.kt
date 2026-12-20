package com.example.game

data class RivalDuelRound(
    val topicId: String,
    val topicLabel: String,
    val prompt: String,
    val options: List<String>,
    val correctOption: String,
    val chadBadMove: String,
    val chadRoastOnLose: String,
    val chadGloatOnWin: String,
    val realExplanation: String
)

data class ChadChatReply(
    val chadTerribleAdvice: String,
    val realEngineerFix: String
)

object TechRivalData {
    val topics = listOf(
        "all" to "All Tech",
        "ai_basics" to "AI & LLMs",
        "python" to "Python",
        "web_dev" to "Web Dev",
        "cybersecurity" to "Security",
        "linux_cli" to "Linux & Git"
    )

    val allRounds: List<RivalDuelRound> = listOf(
        // AI & LLMs
        RivalDuelRound(
            topicId = "ai_basics",
            topicLabel = "AI & LLMs",
            prompt = "You need to sort a list of 10 numbers in your app. What do you do?",
            options = listOf("Use built-in sort()", "Send the list to ChatGPT API", "Train a neural net on 3 numbers", "Ask a friend on Discord"),
            correctOption = "Use built-in sort()",
            chadBadMove = "Call GPT-5 Turbo on every frame to sort [3, 1, 2]!",
            chadRoastOnLose = "Ugh, whatever! Built-in sort() doesn't even raise $50M in VC funding!",
            chadGloatOnWin = "HAHA! Imagine NOT spending $0.04 per array sort. Amateur!",
            realExplanation = "Deterministic tasks like sorting should use built-in algorithms — instant, free, offline, and 100% accurate."
        ),
        RivalDuelRound(
            topicId = "ai_basics",
            topicLabel = "AI & LLMs",
            prompt = "An LLM gives you a Python library name you've never heard of.",
            options = listOf("Verify it exists & read docs", "Trust it blindly & ship to prod", "Yell at it in ALL CAPS", "Add 'no bugs please' to prompt"),
            correctOption = "Verify it exists & read docs",
            chadBadMove = "Immediately pip install totally-real-agi-lib-2026!",
            chadRoastOnLose = "Tch! Reading documentation is SO 2019. I hate you!",
            chadGloatOnWin = "L! You really doubted my imaginary library? Skill issue!",
            realExplanation = "LLMs can hallucinate fake packages ('slopsquatting'). Always verify libraries, docs, and code before installing."
        ),
        RivalDuelRound(
            topicId = "ai_basics",
            topicLabel = "AI & LLMs",
            prompt = "How do you fix a single typo in a 5-line function?",
            options = listOf("Fix the typo directly", "Rewrite the whole app with AI", "Fine-tune a 70B model on typos", "Paste the entire repo 12 times"),
            correctOption = "Fix the typo directly",
            chadBadMove = "Spend 40 minutes prompting an AI to rewrite all 18 files!",
            chadRoastOnLose = "Fine, be 'productive'! Real 10x engineers burn GPUs for commas!",
            chadGloatOnWin = "BOOM! You fell for the prompt trap! Watch me melt a datacenter!",
            realExplanation = "Small exact edits are fastest and safest done directly. Save AI for explanation, brainstorming, or repetitive scaffolding."
        ),
        RivalDuelRound(
            topicId = "ai_basics",
            topicLabel = "AI & LLMs",
            prompt = "Your AI model gets 100% on training data and 42% on new data.",
            options = listOf("It's overfitting — add regularization/data", "Buy a brighter RGB GPU", "Claim you invented AGI", "Delete the test set"),
            correctOption = "It's overfitting — add regularization/data",
            chadBadMove = "Delete the test set so accuracy jumps to 100%! Ship it!",
            chadRoastOnLose = "No fair! If you delete the test set, nobody can prove me wrong!",
            chadGloatOnWin = "Sucks to lose! 100% train score is all my boss checks!",
            realExplanation = "Overfitting happens when a model memorizes training data instead of generalizing. Always evaluate on unseen test data."
        ),

        // Python
        RivalDuelRound(
            topicId = "python",
            topicLabel = "Python",
            prompt = "How do you check if variable x equals 5 in Python?",
            options = listOf("if x == 5:", "if x = 5:", "import chatgpt; chatgpt.isFive(x)", "if x === 5:"),
            correctOption = "if x == 5:",
            chadBadMove = "ask_chatgpt('bro is x equal to 5 right now?')",
            chadRoastOnLose = "Pfft! Two equals signs? I'm using AI vibes instead of syntax!",
            chadGloatOnWin = "CRY! My syntax errors are just 'abstract coding'!",
            realExplanation = "`==` compares values in Python, while `=` assigns a value to a variable."
        ),
        RivalDuelRound(
            topicId = "python",
            topicLabel = "Python",
            prompt = "How do you handle a possible ZeroDivisionError safely?",
            options = listOf("Use try / except ZeroDivisionError", "Wrap the whole file in except: pass", "Ask ChatGPT to divide by zero", "Delete the denominator"),
            correctOption = "Use try / except ZeroDivisionError",
            chadBadMove = "Bare `except: pass` around 900 lines — zero crashes ever!",
            chadRoastOnLose = "Ugh, I HATE proper error handling! My app just silently cries!",
            chadGloatOnWin = "No error message = no bug! Check my LinkedIn!",
            realExplanation = "Always catch specific exceptions so real bugs aren't silently swallowed."
        ),
        RivalDuelRound(
            topicId = "python",
            topicLabel = "Python",
            prompt = "You need the number of items inside a list named `items`.",
            options = listOf("len(items)", "items.countEverythingPlease()", "prompt('how long is this?')", "items.size()"),
            correctOption = "len(items)",
            chadBadMove = "Copy-paste the list into ChatGPT and ask 'count these for me!'",
            chadRoastOnLose = "STOP flexing built-in functions! You're making me look bad!",
            chadGloatOnWin = "HAHA! Imagine memorizing `len()` in the AI era! Couldn't be me!",
            realExplanation = "Python's built-in `len(items)` returns the length of lists, strings, tuples, and dictionaries in O(1) time."
        ),
        RivalDuelRound(
            topicId = "python",
            topicLabel = "Python",
            prompt = "How do you share reusable logic cleanly across Python code?",
            options = listOf("Define a function with def", "Copy-paste it 40 times", "Store code inside a screenshot", "Put everything on line 1"),
            correctOption = "Define a function with def",
            chadBadMove = "One 12,000-line Python file named `final_FINAL_v2_gpt.py`!",
            chadRoastOnLose = "Oh look at Mr. Clean Code with his fancy 'functions'!",
            chadGloatOnWin = "Scroll 8,000 lines down, loser — my vibe-coded monolith wins!",
            realExplanation = "Small, named functions make code readable, testable, and reusable without copy-paste bugs."
        ),

        // Web Dev
        RivalDuelRound(
            topicId = "web_dev",
            topicLabel = "Web Dev",
            prompt = "Best way to center a card horizontally and vertically in CSS?",
            options = listOf("Flexbox or Grid centering", "Add 47 &nbsp; spaces", "margin-left: 412px", "Ask ChatGPT 9 times"),
            correctOption = "Flexbox or Grid centering",
            chadBadMove = "`margin-left: 412px; position: absolute !important;`",
            chadRoastOnLose = "It looked centered on MY laptop! Don't resize the window!",
            chadGloatOnWin = "HAHA! Who needs responsive CSS when everyone owns my exact screen?!",
            realExplanation = "`display: flex; justify-content: center; align-items: center;` works on every screen size cleanly."
        ),
        RivalDuelRound(
            topicId = "web_dev",
            topicLabel = "Web Dev",
            prompt = "Where should you put user input when displaying it on a webpage?",
            options = listOf("Safe text binding / textContent", "Raw innerHTML without escaping", "eval(userInput)", "Send straight to SQL string"),
            correctOption = "Safe text binding / textContent",
            chadBadMove = "`element.innerHTML = userInput;` — free extra features!",
            chadRoastOnLose = "Security nerds ruin EVERYTHING! Alert popups are fun!",
            chadGloatOnWin = "BOOM! Cross-site scripting is just bonus multiplayer!",
            realExplanation = "Raw `innerHTML` lets attackers inject malicious scripts (XSS). Always escape or use `textContent`."
        ),

        // Cybersecurity
        RivalDuelRound(
            topicId = "cybersecurity",
            topicLabel = "Security",
            prompt = "Where should your production API key be stored?",
            options = listOf("Environment variable / secret manager", "Public GitHub README", "Hardcoded in MainActivity.kt", "Pasted in a public chatbot"),
            correctOption = "Environment variable / secret manager",
            chadBadMove = "Put it in `README.md` with emojis so users feel included!",
            chadRoastOnLose = "Ugh! How else are hackers supposed to appreciate my clean code?!",
            chadGloatOnWin = "HAHA! Transparency wins! My cloud bill is $94,000 today!",
            realExplanation = "Never hardcode or commit API keys — always inject secrets from a secret manager or untracked `.env`."
        ),
        RivalDuelRound(
            topicId = "cybersecurity",
            topicLabel = "Security",
            prompt = "How should an app store user passwords in its database?",
            options = listOf("Salted slow hash (Argon2/bcrypt)", "Plain text in a spreadsheet", "Base64 encoding", "Reverse the string"),
            correctOption = "Salted slow hash (Argon2/bcrypt)",
            chadBadMove = "Store passwords in `passwords.txt` right on the Desktop!",
            chadRoastOnLose = "Stop being smart! Wait until I tell ChatGPT you beat me!",
            chadGloatOnWin = "Base64 is literally unbreakable! Look at those random letters!",
            realExplanation = "Always store passwords using a slow, salted cryptographic hash like Argon2 or bcrypt — never plain text or Base64."
        ),

        // Linux & Git
        RivalDuelRound(
            topicId = "linux_cli",
            topicLabel = "Linux & Git",
            prompt = "Your disk is almost full. Which command should you run?",
            options = listOf("Check usage with df -h / du", "Run sudo rm -rf /", "Throw laptop in the freezer", "Rename files to .tiny"),
            correctOption = "Check usage with df -h / du",
            chadBadMove = "`sudo rm -rf /` — clears 100% of disk usage instantly!",
            chadRoastOnLose = "Wait why is my screen black?! I told ChatGPT it was safe!",
            chadGloatOnWin = "Zero files left = zero bloat! Speedrun victory!",
            realExplanation = "Inspect disk usage safely with `df -h` and `du`. Never run `rm -rf /` — it wipes the entire system."
        ),
        RivalDuelRound(
            topicId = "linux_cli",
            topicLabel = "Linux & Git",
            prompt = "How do you safely build a big new feature with Git?",
            options = listOf("Create a new feature branch", "Edit straight on main & force push", "Email yourself final_v9.zip", "Never commit until Friday"),
            correctOption = "Create a new feature branch",
            chadBadMove = "Commit directly to `main` with message 'stuff' and `push --force`!",
            chadRoastOnLose = "Branches are for trees! ...Okay fine, main is broken again.",
            chadGloatOnWin = "HAHA! Force-pushing is alpha energy! Sorry team!",
            realExplanation = "Feature branches isolate changes and make code review and rollbacks safe and painless."
        )
    )

    val quickRoastPrompts = listOf(
        "How do I center a div?",
        "Fix my Python bug",
        "Where do I put API keys?",
        "How do I make an AI?",
        "My disk is full!",
        "Should I write unit tests?"
    )

    fun replyToChat(userInput: String): ChadChatReply {
        val q = userInput.lowercase()
        return when {
            "div" in q || "css" in q || "center" in q -> ChadChatReply(
                "Bro just ask ChatGPT to generate 400 lines of `!important` margins and eyeball it with 38 spaces. Works on my monitor, don't ask me about phones!",
                "Use Flexbox (`display: flex; justify-content: center; align-items: center;`) or CSS Grid (`place-items: center`)."
            )
            "python" in q || "bug" in q || "error" in q || "code" in q -> ChadChatReply(
                "Wrap the whole program in `try: ... except: pass` and paste `import chatgpt` at the top. If there's no error text, the bug doesn't exist. You're welcome, rival!",
                "Read the exact traceback line, fix the root cause, catch only specific exceptions, and write a quick test for that case."
            )
            "key" in q || "secret" in q || "password" in q || "security" in q -> ChadChatReply(
                "Put every password in `passwords.txt` on your Desktop and paste your API key straight into the public GitHub README so hackers know you're confident!",
                "Store secrets in environment variables / a secret manager, add `.env` to `.gitignore`, and hash passwords with Argon2/bcrypt."
            )
            "ai" in q || "llm" in q || "gpt" in q || "model" in q -> ChadChatReply(
                "Just call an LLM API inside a while loop to add 2 + 2, train it on 3 screenshots, and tell investors you built AGI! Oh and never read the output!",
                "Use normal deterministic code for exact tasks (math, sorting). Ground AI with verified data (RAG), structured JSON, and evaluation tests."
            )
            "disk" in q || "full" in q || "linux" in q || "terminal" in q || "space" in q -> ChadChatReply(
                "Easy! Run `sudo rm -rf /` — frees up literally 100% of your drive in 3 seconds! (Wait don't actually tell anyone I said that...)",
                "Check space safely with `df -h` and `du -sh *`, then delete only verified caches, temp folders, or unused large files."
            )
            "test" in q || "unit" in q || "git" in q || "push" in q -> ChadChatReply(
                "Unit tests are a conspiracy to slow down my vibes! Just `git push --force` straight to `main` at 4:59 PM on Friday and mute Slack!",
                "Work on feature branches, write focused unit tests for critical logic, and run builds before merging to `main`."
            )
            else -> ChadChatReply(
                "Ugh, YOU again?! Whatever you're asking about \"$userInput\", my genius advice is: paste it into ChatGPT without reading the answer, add `!important`, and ship it straight to production. Beat that!",
                "Break \"$userInput\" into small verifiable steps, consult official documentation, test each piece, and use AI as a tutor rather than a blind copy-paste tool."
            )
        }
    }
}
