object WordCounter {
    private val wordPattern = Regex("[A-Za-z]+(?:-[A-Za-z]+)?")

    fun count(text: String, stopWords: List<String> = emptyList(), indexEnabled: Boolean = false): WordCountResult {
        val allWords = wordPattern.findAll(text)
            .filter { it.value.lowercase() !in stopWords }
            .map { it.value }
            .toList()
        val totalWordsCount = allWords.size
        val uniqueWords = allWords
            .distinctBy { it.lowercase() }
            .toList()
        val uniqueWordsCount = uniqueWords.size
        val averageWordsLength = allWords.map { it.length }.average()
        val indexedWords = if (indexEnabled) uniqueWords.sortedBy { it.lowercase() }.toList() else null

        return WordCountResult(
            wordCount = totalWordsCount,
            uniqueWordCount = uniqueWordsCount,
            averageWordLength = averageWordsLength,
            indexedWords = indexedWords,
        )
    }
}