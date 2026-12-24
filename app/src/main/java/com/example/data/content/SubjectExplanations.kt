package com.example.data.content

/**
 * Rich, beginner-friendly teaching explanations for every non-language concept.
 * Provides: (meaning / what it does, concrete example/code, output/result).
 */
data class ConceptExplanation(
    val meaning: String,
    val example: String = "",
    val result: String = "",
    val isCode: Boolean = false
)

object SubjectExplanations {

    private val techMap: Map<String, ConceptExplanation> by lazy {
        buildMap {
            putAll(PythonExplanations.items)
            putAll(AiExplanations.items)
            putAll(WebDevExplanations.items)
            putAll(CyberExplanations.items)
            putAll(LinuxExplanations.items)
            putAll(KnowledgeExplanations.items)
        }
    }

    /**
     * Returns a genuine explanation for every subject concept — never echoes `answer` as its own meaning.
     */
    fun lookup(courseId: String, topicTitle: String, question: String, answer: String): ConceptExplanation {
        // 1. Exact course+answer match
        techMap["$courseId::$answer"]?.let { return it }
        // 2. Exact answer match
        techMap[answer]?.let { return it }
        // 3. Math auto-solver for crisp step-by-step teaching!
        if (courseId == "math") {
            return explainMath(question, answer)
        }
        // 4. Smart fallback that NEVER repeats answer verbatim as the definition
        return ConceptExplanation(
            meaning = "The answer to \"${question.trimEnd('?')}\" is $answer — a core concept in $topicTitle.",
            example = question,
            result = answer,
            isCode = looksLikeCode(answer)
        )
    }

    fun looksLikeCode(text: String): Boolean {
        val t = text.trim()
        return t.contains("()") || t.contains("<") && t.contains(">") ||
            t.startsWith("git ") || t.startsWith("ls") || t.startsWith("cd ") ||
            t.startsWith("chmod") || t.startsWith("rm ") || t.startsWith("cat ") ||
            t.startsWith("pwd") || t.startsWith("mkdir") || t.startsWith("touch ") ||
            t.startsWith("cp ") || t.startsWith("mv ") || t.startsWith("echo ") ||
            t.startsWith("grep") || t.startsWith("ssh ") || t.startsWith("scp ") ||
            t.startsWith("curl ") || t.startsWith("sudo") || t.startsWith("def ") ||
            t.startsWith("if ") || t.startsWith("with ") || t.startsWith("import ") ||
            t.startsWith("@") || t.startsWith("f\"") || t.startsWith("s.") ||
            t.startsWith("d.") || t.startsWith("a[:") || t.startsWith("[x*") ||
            t.startsWith("lst.") || t.startsWith("arr.") || t.startsWith("json.") ||
            t.startsWith("box-sizing") || t.startsWith("position:") || t.startsWith("--primary") ||
            t.startsWith("justify/") || t.startsWith("user?.") || t.startsWith("{ ...") ||
            t == "===" || t == "==" || t == "!=" || t == "//" || t == "**" || t == "&&" || t == "||" || t == ">>" || t == ">" ||
            t == "{}" || t == "#" || t == "%" || t == "??" || t.startsWith("\\n") || t.startsWith("\\t")
    }

    private fun explainMath(question: String, answer: String): ConceptExplanation {
        val cleanQ = question.replace("What is ", "").replace("Calculate ", "").replace("?", "").trim()
        val tip = when {
            question.contains("×") -> "Multiply step-by-step by breaking big numbers into tens and ones."
            question.contains("÷") -> "Division splits the first number into equal groups — verify by multiplying back!"
            question.contains("%") -> "Convert percent to a decimal (divide by 100), then multiply by the whole."
            question.contains("/") && question.contains("+") -> "Convert both fractions to a common denominator before adding the tops."
            question.contains("²") -> "Squaring multiplies a number by itself once."
            question.contains("³") -> "Cubing multiplies a number by itself three times."
            question.contains("root") -> "Find the number that multiplies by itself to give the value inside."
            question.contains("x") -> "Undo addition/subtraction first, then divide/multiply to isolate x."
            question.contains("triangle") -> "Every triangle's three interior angles always add up to 180°."
            question.contains("Area") -> "Area measures flat surface space inside a shape."
            question.contains("Perimeter") -> "Perimeter is the total distance around all outer edges."
            question.contains("circle") -> "A full turn around any circle measures 360 degrees."
            question.contains("Volume") -> "Volume measures 3D space inside (length × width × height)."
            question.contains("+") -> "Group tens together and ones together for quick mental addition."
            question.contains("-") -> "Count up from the smaller number to the larger one, or subtract tens then ones."
            else -> "Follow the order of operations (brackets, powers, multiply/divide, add/subtract)."
        }
        return ConceptExplanation(
            meaning = tip,
            example = cleanQ,
            result = answer,
            isCode = false
        )
    }
}
