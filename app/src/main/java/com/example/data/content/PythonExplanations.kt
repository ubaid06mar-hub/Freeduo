package com.example.data.content

object PythonExplanations {
    val items: Map<String, ConceptExplanation> = mapOf(
        // Variables & Types
        "python::print()" to ConceptExplanation(
            "Displays text, numbers, or variables on the console screen.",
            "print(\"Hello, Pengo!\")",
            "Hello, Pengo!",
            isCode = true
        ),
        "python::int" to ConceptExplanation(
            "Stores whole numbers without decimals (positive, negative, or zero).",
            "age = 42\nprint(type(age))",
            "<class 'int'>",
            isCode = true
        ),
        "python::str" to ConceptExplanation(
            "Stores sequences of text characters wrapped in single or double quotes.",
            "name = \"Pengo\"\nprint(type(name))",
            "<class 'str'>",
            isCode = true
        ),
        "python::True" to ConceptExplanation(
            "Python's boolean literal for truth — must start with a capital T.",
            "is_free = True\nprint(is_free)",
            "True",
            isCode = true
        ),
        "python::float" to ConceptExplanation(
            "Stores decimal (floating-point) numbers for precise measurements.",
            "pi = 3.14\nprint(type(pi))",
            "<class 'float'>",
            isCode = true
        ),
        "python::int(\"7\")" to ConceptExplanation(
            "Converts numeric text into a real integer so you can do math with it.",
            "print(int(\"7\") + 3)",
            "10",
            isCode = true
        ),
        "python::type(x)" to ConceptExplanation(
            "Inspects and returns the exact data type of any variable or value.",
            "x = 9.5\nprint(type(x))",
            "<class 'float'>",
            isCode = true
        ),
        "python::input()" to ConceptExplanation(
            "Pauses the program and reads text typed by the user as a string.",
            "name = input(\"Name? \")",
            "\"Ali\" (always returns str)",
            isCode = true
        ),
        "python::None" to ConceptExplanation(
            "Represents the intentional absence of a value (like null in other languages).",
            "result = None\nprint(result is None)",
            "True",
            isCode = true
        ),
        "python::list" to ConceptExplanation(
            "An ordered collection you can modify — add, remove, or reorder items.",
            "nums = [1, 2, 3]\nnums.append(4)",
            "[1, 2, 3, 4]",
            isCode = true
        ),
        "python::tuple" to ConceptExplanation(
            "An ordered collection that CANNOT be modified after creation (immutable).",
            "pt = (10, 20)\nprint(pt[0])",
            "10 (fixed pair)",
            isCode = true
        ),
        "python::set" to ConceptExplanation(
            "An unordered collection that automatically removes duplicate items.",
            "print(set([1, 2, 2, 3]))",
            "{1, 2, 3}",
            isCode = true
        ),
        // Lists & Dicts
        "python::0" to ConceptExplanation(
            "Python uses zero-based indexing, so the very first element is at index 0.",
            "items = ['a', 'b', 'c']\nprint(items[0])",
            "a",
            isCode = true
        ),
        "python::len(x)" to ConceptExplanation(
            "Returns how many items are in a list, string, tuple, or dictionary.",
            "len([10, 20, 30])",
            "3",
            isCode = true
        ),
        "python::append()" to ConceptExplanation(
            "Adds a single new item to the very end of an existing list.",
            "a = [1, 2]; a.append(3)",
            "[1, 2, 3]",
            isCode = true
        ),
        "python::{}" to ConceptExplanation(
            "Curly braces define a dictionary storing key → value pairs.",
            "user = {\"name\": \"Pengo\"}",
            "user[\"name\"] -> \"Pengo\"",
            isCode = true
        ),
        "python::-1" to ConceptExplanation(
            "Negative index -1 jumps directly to the last item in a list or string.",
            "['x', 'y', 'z'][-1]",
            "z",
            isCode = true
        ),
        "python::pop()" to ConceptExplanation(
            "Removes the last item from a list AND hands that removed item back.",
            "a = [1, 2, 3]; x = a.pop()",
            "x = 3, a = [1, 2]",
            isCode = true
        ),
        "python::lst.sort()" to ConceptExplanation(
            "Sorts the list itself directly in ascending order (modifies in place).",
            "n = [3, 1, 2]; n.sort()",
            "[1, 2, 3]",
            isCode = true
        ),
        "python::d.get(\"k\")" to ConceptExplanation(
            "Looks up a dictionary key safely — returns None instead of crashing if missing.",
            "{\"a\": 1}.get(\"k\")",
            "None (no KeyError)",
            isCode = true
        ),
        "python::d.items()" to ConceptExplanation(
            "Returns all (key, value) pairs so you can loop over both at once.",
            "for k, v in d.items(): print(k, v)",
            "a 1",
            isCode = true
        ),
        "python::a[:3]" to ConceptExplanation(
            "Slicing grabs elements from index 0 up to (not including) index 3.",
            "[10, 20, 30, 40][:3]",
            "[10, 20, 30]",
            isCode = true
        ),
        "python::x in a" to ConceptExplanation(
            "Checks membership — returns True if x is found inside collection a.",
            "2 in [1, 2, 3]",
            "True",
            isCode = true
        ),
        "python::[x*x for x in range(5)]" to ConceptExplanation(
            "List comprehension builds a new transformed list cleanly in one line.",
            "[x*x for x in range(5)]",
            "[0, 1, 4, 9, 16]",
            isCode = true
        ),
        // Loops & Logic
        "python::==" to ConceptExplanation(
            "Checks whether two values are equal (single = assigns a variable instead).",
            "5 == 5",
            "True",
            isCode = true
        ),
        "python::while" to ConceptExplanation(
            "Repeats a block of code for as long as its condition stays True.",
            "while n > 0: n -= 1",
            "Stops when n hits 0",
            isCode = true
        ),
        "python::break" to ConceptExplanation(
            "Immediately exits the current loop early, skipping remaining turns.",
            "for i in range(5):\n  if i == 2: break",
            "Stops at 2",
            isCode = true
        ),
        "python::elif" to ConceptExplanation(
            "Short for 'else if' — checks a backup condition when the first if is False.",
            "if x > 0: ...\nelif x == 0: ...",
            "Picks first match",
            isCode = true
        ),
        "python::continue" to ConceptExplanation(
            "Skips the rest of the current turn and jumps straight to the next loop item.",
            "if x == 2: continue",
            "Skips 2, keeps looping",
            isCode = true
        ),
        "python::pass" to ConceptExplanation(
            "A placeholder that does nothing so Python doesn't raise an empty-block error.",
            "def todo():\n  pass",
            "Runs with no error",
            isCode = true
        ),
        "python::!=" to ConceptExplanation(
            "Checks whether two values are NOT equal to each other.",
            "3 != 4",
            "True",
            isCode = true
        ),
        "python::range(3)" to ConceptExplanation(
            "Generates a sequence of whole numbers starting at 0 up to (not including) 3.",
            "list(range(3))",
            "[0, 1, 2]",
            isCode = true
        ),
        "python::enumerate(a)" to ConceptExplanation(
            "Loops through a list while giving you both the index AND the value.",
            "for i, v in enumerate(['a','b']):",
            "(0, 'a'), (1, 'b')",
            isCode = true
        ),
        "python::zip(a, b)" to ConceptExplanation(
            "Pairs items from two lists side-by-side in a single loop.",
            "list(zip([1,2], ['a','b']))",
            "[(1, 'a'), (2, 'b')]",
            isCode = true
        ),
        "python:://" to ConceptExplanation(
            "Floor division divides and drops the decimal remainder (rounds down).",
            "7 // 2",
            "3 (not 3.5)",
            isCode = true
        ),
        "python::%" to ConceptExplanation(
            "Modulo returns the remainder left over after division.",
            "7 % 3",
            "1 (remainder)",
            isCode = true
        ),
        // Functions & Scope
        "python::def" to ConceptExplanation(
            "Keyword used to declare a reusable function block with a name and parameters.",
            "def hi(): print(\"Hi!\")\nhi()",
            "Hi!",
            isCode = true
        ),
        "python::return" to ConceptExplanation(
            "Ends a function and sends a computed result back to the caller.",
            "def add(a, b): return a + b\nadd(2, 3)",
            "5",
            isCode = true
        ),
        "python::#" to ConceptExplanation(
            "Starts a single-line comment — Python completely ignores everything after #.",
            "# Save score\nscore = 10",
            "Note for humans only",
            isCode = true
        ),
        "python::**" to ConceptExplanation(
            "Raises the left number to the power of the right number (exponent).",
            "2 ** 5",
            "32",
            isCode = true
        ),
        "python::lambda" to ConceptExplanation(
            "Creates a tiny one-line unnamed function for quick callbacks or sorting.",
            "sq = lambda x: x * x\nsq(4)",
            "16",
            isCode = true
        ),
        "python::*args" to ConceptExplanation(
            "Collects any number of extra positional arguments into a tuple.",
            "def f(*args): return len(args)\nf(1, 2, 3)",
            "3",
            isCode = true
        ),
        "python::**kwargs" to ConceptExplanation(
            "Collects any number of named keyword arguments into a dictionary.",
            "def f(**kw): return kw['a']\nf(a=9)",
            "9",
            isCode = true
        ),
        "python::yield" to ConceptExplanation(
            "Pauses a generator function and hands back one value at a time (saves RAM).",
            "def gen(): yield 1; yield 2",
            "Produces 1, then 2",
            isCode = true
        ),
        "python::@decorator" to ConceptExplanation(
            "Wraps a function with extra behavior (like logging or caching) cleanly above it.",
            "@cache\ndef fib(n): ...",
            "Adds behavior to fib",
            isCode = true
        ),
        "python::def f(x=1):" to ConceptExplanation(
            "Sets a default parameter value used whenever the caller omits that argument.",
            "def f(x=1): return x*2\nf()",
            "2",
            isCode = true
        ),
        "python::super()" to ConceptExplanation(
            "Calls a method or constructor from the parent class inside a subclass.",
            "super().__init__()",
            "Runs parent setup",
            isCode = true
        ),
        "python::Docstring" to ConceptExplanation(
            "Triple-quoted explanation right inside a function/class used by help tools.",
            "def f(): \"\"\"Adds tax.\"\"\"",
            "Readable via help(f)",
            isCode = true
        ),
        // Strings & Files
        "python::s.upper()" to ConceptExplanation(
            "Returns a brand-new string with every letter converted to UPPERCASE.",
            "\"pengo\".upper()",
            "\"PENGO\"",
            isCode = true
        ),
        "python::s.split()" to ConceptExplanation(
            "Breaks a sentence into a list of separate word strings.",
            "\"hi pengo\".split()",
            "['hi', 'pengo']",
            isCode = true
        ),
        "python::f\"...\"" to ConceptExplanation(
            "f-strings let you drop variables straight inside {curly braces} in text.",
            "x = 5; f\"Score: {x}\"",
            "\"Score: 5\"",
            isCode = true
        ),
        "python::','.join(lst)" to ConceptExplanation(
            "Glues every string in a list together using the separator in front of .join.",
            "','.join(['a','b','c'])",
            "\"a,b,c\"",
            isCode = true
        ),
        "python::s.strip()" to ConceptExplanation(
            "Removes unwanted spaces and newlines from both ends of a string.",
            "\"  hi  \".strip()",
            "\"hi\"",
            isCode = true
        ),
        "python::s.replace(\"a\",\"b\")" to ConceptExplanation(
            "Returns a new string with every matching substring swapped out.",
            "\"cat\".replace(\"c\",\"b\")",
            "\"bat\"",
            isCode = true
        ),
        "python::s.startswith(\"Py\")" to ConceptExplanation(
            "Checks if a string begins with a specific prefix and returns True/False.",
            "\"Python\".startswith(\"Py\")",
            "True",
            isCode = true
        ),
        "python::s[::-1]" to ConceptExplanation(
            "Slice with step -1 walks backwards to reverse any string or list.",
            "\"abc\"[::-1]",
            "\"cba\"",
            isCode = true
        ),
        "python::with open(...) as f:" to ConceptExplanation(
            "Context manager opens a file and guarantees it closes automatically, even on error.",
            "with open('a.txt') as f: data = f.read()",
            "File auto-closed safely",
            isCode = true
        ),
        "python::\"a\"" to ConceptExplanation(
            "Append mode adds new text to the end of a file without erasing existing lines.",
            "open('log.txt', 'a')",
            "Keeps old content",
            isCode = true
        ),
        "python::\\n" to ConceptExplanation(
            "Escape sequence that inserts a line break (starts a new line of text).",
            "print(\"A\\nB\")",
            "A\nB",
            isCode = true
        ),
        "python::\\t" to ConceptExplanation(
            "Escape sequence that inserts a horizontal tab spacing.",
            "print(\"A\\tB\")",
            "A    B",
            isCode = true
        ),
        // Clean Code & OOP
        "python::4 spaces" to ConceptExplanation(
            "Python uses indentation instead of { } braces — PEP 8 standard is 4 spaces.",
            "if ok:\n    print('yes')",
            "Clean, valid block",
            isCode = true
        ),
        "python::try / except" to ConceptExplanation(
            "Catches runtime errors gracefully so your program recovers instead of crashing.",
            "try: x = 1/0\nexcept ZeroDivisionError: x = 0",
            "x = 0 (no crash)",
            isCode = true
        ),
        "python::import math" to ConceptExplanation(
            "Loads a standard library module so you can call its tools like math.sqrt().",
            "import math; math.sqrt(9)",
            "3.0",
            isCode = true
        ),
        "python::__init__" to ConceptExplanation(
            "Special constructor method that runs automatically when creating a new object.",
            "def __init__(self, name):\n  self.name = name",
            "Sets initial fields",
            isCode = true
        ),
        "python::self" to ConceptExplanation(
            "Refers to the specific object instance calling a method inside a class.",
            "def hi(self): print(self.name)",
            "Accesses own data",
            isCode = true
        ),
        "python::finally" to ConceptExplanation(
            "Cleanup block that ALWAYS runs at the end — whether an error happened or not.",
            "try: ...\nfinally: close()",
            "Guaranteed cleanup",
            isCode = true
        ),
        "python::raise" to ConceptExplanation(
            "Deliberately triggers an exception when invalid input or state occurs.",
            "if x < 0: raise ValueError()",
            "Stops with clear error",
            isCode = true
        ),
        "python::@dataclass" to ConceptExplanation(
            "Auto-generates __init__, printing, and equality methods for data-holding classes.",
            "@dataclass\nclass Point: x: int; y: int",
            "No boilerplate needed",
            isCode = true
        ),
        "python::if __name__ == \"__main__\":" to ConceptExplanation(
            "Runs startup code ONLY when executed directly — not when imported elsewhere.",
            "if __name__ == \"__main__\":\n  main()",
            "Safe reusable module",
            isCode = true
        ),
        "python::json.loads()" to ConceptExplanation(
            "Parses a JSON-formatted text string into Python dicts and lists.",
            "json.loads('{\"x\": 1}')",
            "{'x': 1}",
            isCode = true
        ),
        "python::venv" to ConceptExplanation(
            "Creates an isolated Python environment so each project keeps its own packages.",
            "python -m venv .venv",
            "Clean project folder",
            isCode = true
        ),
        "python::unittest" to ConceptExplanation(
            "Python's built-in framework for writing automated tests to verify your code.",
            "self.assertEqual(2+2, 4)",
            "OK (test passed)",
            isCode = true
        )
    )
}
