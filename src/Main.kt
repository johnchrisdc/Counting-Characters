//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val word = "grass  G".lowercase().replace(" ", "")
    val charMap = mutableMapOf<Char, Int>()

    word.forEach {
        val count = charMap.get(it) ?: 0
        charMap.put(it, count + 1)
    }

    val hasRepeatingChar = charMap.toList().sortedByDescending { it.second }.filter { it.second > 1 }.isNotEmpty()

    if (hasRepeatingChar) {
        charMap.toList().sortedByDescending { it.second }.toMap().firstNotNullOf {
            println("${it.key}")
        }
    } else {
        println("No repeating characters")
    }
}