object WordCounter {
    private val wordPattern = Regex("[a-zA-Z]+")

    fun count(text: String): Int {
        return wordPattern.findAll(text).count()
    }
}