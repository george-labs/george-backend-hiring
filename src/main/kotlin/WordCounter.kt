object WordCounter {
    private val wordPattern = Regex("[a-zA-Z]+")

    fun count(text: String, stopWords: List<String>): Int {
        return wordPattern.findAll(text)
            .count {it.value.lowercase() !in stopWords}
    }
}