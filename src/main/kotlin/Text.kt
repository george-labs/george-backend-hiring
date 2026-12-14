/**
 * Represents a block of text and provides methods for text analysis.
 *
 * @property textBlock The text to be analyzed.
 */
class Text(val textBlock: String) {

    /**
     * Counts the number of words in the text block.
     *
     * The text is split by spaces, and only words consisting entirely
     * of English alphabetic characters (a-z, A-Z) are counted.
     * Words containing numbers, punctuation, or special characters
     * are excluded.
     *
     * @return The number of valid words in the text block.
     */
    fun countNumberOfWords(): Int {
        val listOfWords = textBlock.split(" ")
        val numberOfWords = listOfWords.count { it.matches(Regex("[a-zA-Z]+")) }
        return numberOfWords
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