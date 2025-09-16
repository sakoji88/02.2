
fun main() {
    println("Введите строку:")
    val input = readLine() ?: ""

    if (input.isEmpty()) {
        println("Пустая строка")
        return
    }

    // Подсчитываем количество каждого символа
    val charCount = mutableMapOf<Char, Int>()

    for (char in input) {
        charCount[char] = charCount.getOrDefault(char, 0) + 1
    }

    // Сортируем по алфавиту и выводим
    val sortedChars = charCount.toSortedMap()

    println("Результат:")
    for ((char, count) in sortedChars) {
        println("$char - $count")
    }
}