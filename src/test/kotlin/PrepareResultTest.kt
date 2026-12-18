import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class PrepareResultTest {

    @Test
    fun `should prepare the results correctly with unique and total no of words`() {
        assertEquals("Number of words: 3, unique: 2", prepareResults(WordCountResult(3, 2))) {
            "Should prepare the results correctly with unique and total no of words"
        }
    }
}