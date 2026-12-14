import java.io.File

/**
 * Represents a block of text and provides methods for text analysis.
 *
 * @property filePath The file whose text content will be analyzed
 * @property stopWordsFilePath The file that contains all the stopwords
 *
 */
class Text(val filePath: String, val stopWordsFilePath: String, val inputData: String) {
    // Secondary constructor that takes age as a
    // String and converts it to an Int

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
        val stopWords = getStopWords()
        val numberOfWords = if (!filePath.isEmpty()){
            val listOfWords = getWordsFromFilePath()
            listOfWords.filter { !stopWords.contains(it) }.count { it.matches(Regex("[a-zA-Z]+")) }
        }
        else {
            val listOfWords = inputData.split(Regex("\\s+"))
            listOfWords.filter { !stopWords.contains(it) }.count { it.matches(Regex("[a-zA-Z]+")) }
        }

        return numberOfWords
    }

    /**
     * Reads the file at [filePath] and splits its contents into words
     * using whitespace as a delimiter.
     *
     * @return A list of words extracted from all lines of the file.
     * @throws java.io.IOException If an error occurs while reading the file.
     */
    private fun getWordsFromFilePath(): List<String> {

        val file = File(filePath)
        return try {
            return file.readLines().flatMap { line -> line.split(Regex("\\s+")) }
        }
        catch (e: Exception) {
             listOf<String>()
        }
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

        } catch (_: NullPointerException) {
            return hashSetOf()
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