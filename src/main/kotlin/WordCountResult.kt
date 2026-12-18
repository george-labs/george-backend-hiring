data class WordCountResult(
    val wordCount: Int,
    val uniqueWordCount: Int,
    val averageWordLength: Double,
    val indexedWords: List<String>? = null
)
