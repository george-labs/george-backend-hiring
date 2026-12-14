import java.io.File

/**
 * Represents a block of text and provides methods for text analysis.
 *
 * @property textBlock The text to be analyzed.
 */
class Text(val textBlock: String, val stopWordsFilePath: String) {

    /**
     * Counts the number of words in the text block.
     *
     * The text is split by spaces, and only words consisting entirely
     * of English alphabetic characters (a-z, A-Z) are counted.
     * Words containing numbers, punctuation, or special characters and words
     * in the file stopwords.txt
     * are excluded.
     *
     * @return The number of valid words in the text block.
     */
    fun countNumberOfWords(): Int {
        val listOfWords = textBlock.split(" ")
        val stopWords = getStopWords()
        val numberOfWords = listOfWords.filter { !stopWords.contains(it) }.count { it.matches(Regex("[a-zA-Z]+")) }
        return numberOfWords
    }

    /**
     * Reads stop words from the file specified by [stopWordsFilePath].
     *
     * Each line is treated as a separate stop word. The words are stored
     * in a [HashSet] to eliminate duplicates and enable efficient lookups.
     *
     * @return A set containing all unique stop words from the file.
     * @return an empty Hashset if the path is incorrect.
     */
    private fun getStopWords(): HashSet<String> {
        try {
            val file = File(stopWordsFilePath)
            return file.readLines().toHashSet()

        } catch (e: NullPointerException) {
            return HashSet<String>()
        }
    }

    /**
     * Generates a formatted message containing the number of words
     * in the text block.
     *
     * @return A string displaying the number of words calculated
     * by [countNumberOfWords].
     */
    fun getOutputMessage(): String {
        return "Number of words: ${countNumberOfWords()}"
    }
}