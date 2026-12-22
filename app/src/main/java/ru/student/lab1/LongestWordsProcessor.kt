package ru.student.lab1

class LongestWordsProcessor {

    // Возвращает 5 самых длинных слов текста (без повторов), от длинных к коротким
    fun findFiveLongestWords(text: String): List<String> =
        Regex("\\p{L}+")
            .findAll(text)
            .map { it.value.lowercase() }
            .distinct()
            .sortedByDescending { it.length }
            .take(5)
            .toList()
}
