object WordCounter {
    private val wordPattern = Regex("[A-Za-z]+(?:-[A-Za-z]+)?")

    fun count(text: String, stopWords: List<String> = emptyList()): WordCountResult {
        val allWords = wordPattern.findAll(text)
            .filter { it.value.lowercase() !in stopWords }
            .toList()
        val totalWordsCount = allWords.size
        val uniqueWordsCount = allWords.map { it.value.lowercase() }
            .distinct()
            .count()
        return WordCountResult(
            totalWordsCount,
            uniqueWordsCount
        )
    }
}