import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class PrepareResultTest {

    @Test
    fun `should prepare the results correctly with unique and total no of words`() {
        assertEquals("Number of words: 3, unique: 2; average word length: 2.33 characters", prepareResults(WordCountResult(3, 2, 2.33))) {
            "Should prepare the results correctly with unique and total no of words"
        }
    }

    @Test
    fun `should show up to two decimal pointers in the output for average length of the words`() {
        assertEquals("Number of words: 3, unique: 2; average word length: 2.33 characters", prepareResults(WordCountResult(3, 2, 2.33333))) {
            "Should print the average length of hte words up to two decimal pointers in the output for average length of the words"
        }
    }
}