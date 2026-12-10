import java.util.Locale.getDefault

class Counter {
    fun count(text: List<String>, stopWords: List<String>) : Int {
        val lowercaseStopWords = stopWords.map { it.lowercase(getDefault()) }.toSet()
        var count = 0
        text.forEach { count += countWordsPerLine(it, lowercaseStopWords) }

        return count;
    }

    private fun countWordsPerLine(line: String, lowercaseStopWords: Set<String>) : Int {
        val words = line.split(" ")
            .filter { it.matches(regex) }
            .map { it.lowercase(getDefault()) }
            .filter {  it !in lowercaseStopWords }
        return words.count().toInt()
    }

    companion object {
        private val regex = "[a-z,A-Z]+".toRegex()
    }
}
