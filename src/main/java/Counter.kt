import java.util.Locale.getDefault

class Counter {
    fun count(text: String, stopWords: List<String>) : Int {
        val lowercaseStopWords = stopWords.map { it.lowercase(getDefault()) }.toSet()

        val words = text.split(" ")
            .filter { it.matches(regex) }
            .map { it.lowercase(getDefault()) }
            .filter {  it !in lowercaseStopWords }
        return words.count().toInt()
    }

    companion object {
        private val regex = "[a-z,A-Z]+".toRegex()
    }
}
