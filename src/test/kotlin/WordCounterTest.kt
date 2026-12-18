import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class WordCounterTest {

    @Test
    fun `should count the number of words`() {
        assertEquals(2, WordCounter.count("Hello World!", emptyList())) {
            "Should count the number of words"
        }
    }

    @Test
    fun `should not count numbers as words`() {
        assertEquals(0, WordCounter.count("123 456", emptyList())) {
            "Should not count numbers as words"
        }
    }

    @Test
    fun `should recognize words with any kind of separator`() {
        assertEquals(4, WordCounter.count("Hello world,Hello , World", emptyList())) {
            "Should recognize words with any kind of separator (e.g. ',')"
        }
    }
}