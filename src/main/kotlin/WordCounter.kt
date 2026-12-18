object WordCounter {
    private val wordPattern = Regex("[a-zA-Z]+")

    fun count(text: String, stopWords: List<String>): WordCountResult {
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