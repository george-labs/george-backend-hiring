import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class WordCounterTest {

    @Test
    fun `should count the number of words`() {
        assertEquals(2, WordCounter.count("Hello World!", emptyList()).wordCount) {
            "Should count the number of words"
        }
    }

    @Test
    fun `should not count numbers as words`() {
        assertEquals(0, WordCounter.count("123 456", emptyList()).wordCount) {
            "Should not count numbers as words"
        }
    }

    @Test
    fun `should recognize words with any kind of separator`() {
        assertEquals(4, WordCounter.count("Hello world,Hello , World", emptyList()).wordCount) {
            "Should recognize words with any kind of separator (e.g. ',')"
        }
    }

    @Test
    fun `should not count stop words`() {
        assertEquals(2, WordCounter.count("Hello from the world", listOf("from", "the")).wordCount) {
            "Should not count stop words"
        }
    }

    @Test
    fun `should return zero if we are passing only stop words upper or lower case to count`() {
        assertEquals(0, WordCounter.count("and And the The THE", listOf("and", "the")).wordCount) {
            "Should not count stop words with no case sensitivity"
        }
    }

    @Test
    fun `should count the unique words with ignoring the case sensitivity`() {
        assertEquals(2, WordCounter.count("AAA Aaa bb BB Bb", emptyList()).uniqueWordCount) {
            "Unique words should be counted correctly"
        }
    }

    @Test
    fun `should count the no of unique words excluding stop words`() {
        assertEquals(2, WordCounter.count("AAA Aaa bb BB Bb and from", listOf("and", "from")).uniqueWordCount) {
            "Unique words should be counted correctly excluding the stop words"
        }
    }
}