import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class WordCounterTest {

    @Test
    fun `should count the number of words`() {
        assertEquals(WordCounter.count("Hello World!"), 2) {
            "Should count the number of words"
        }
    }

    @Test
    fun `should not count numbers as words`() {
        assertEquals(WordCounter.count("123 456"), 0) {
            "Should not count numbers as words"
        }
    }

    @Test
    fun `should recognize words with any kind of separator`() {
        assertEquals(WordCounter.count("Hello world,Hello , World"), 4) {
            "Should recognize words with any kind of separator (e.g. ',')"
        }
    }
}