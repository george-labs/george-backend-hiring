import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class WordCounterTest {

    @Test
    fun `should count the number of words`() {
        assertEquals(2, WordCounter.count("Hello World!").wordCount) {
            "Should count the number of words"
        }
    }

    @Test
    fun `should not count numbers as words`() {
        assertEquals(0, WordCounter.count("123 456").wordCount) {
            "Should not count numbers as words"
        }
    }

    @Test
    fun `should recognize words with any kind of separator`() {
        assertEquals(4, WordCounter.count("Hello world,Hello , World").wordCount) {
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
        assertEquals(2, WordCounter.count("AAA Aaa bb BB Bb").uniqueWordCount) {
            "Unique words should be counted correctly"
        }
    }

    @Test
    fun `should count the no of unique words excluding stop words`() {
        assertEquals(2, WordCounter.count("AAA Aaa bb BB Bb and from", listOf("and", "from")).uniqueWordCount) {
            "Unique words should be counted correctly excluding the stop words"
        }
    }

    @Test
    fun `should not count the hyphened words twice`() {
        assertEquals(1, WordCounter.count("Non-Stop").wordCount) {
            "Should not count hyphened words twice"
        }
    }

    @Test
    fun `should count hte unique words fien with the hyphened words`() {
        assertEquals(1, WordCounter.count("Humpty-Dumpty humpty-dumpty").uniqueWordCount) {
            "Unique words should be counted correctly with ignoring case sensitivity for hyphened words"
        }
    }

    @Test
    fun `should count the hyphened words with stop words`() {
        assertEquals(1, WordCounter.count("Humpty-Dumpty from", listOf("from")).wordCount) {
            "Hyphened words should be counted correctly with stop words"
        }
    }

    @Test
    fun `should calculate the average length of the all words excluding stop words`() {
        assertEquals(5.0 , WordCounter.count("Hello World from and", listOf("from", "and")).averageWordLength) {
            "Should calculate the average length of the all words excluding stop words"
        }
    }

    @Test
    fun `should calculate the indexed words excluding stop words`() {
        assertEquals(listOf("had", "lamb", "little", "Mary"), WordCounter.count("Mary had a little lamb", listOf("a"), indexEnabled = true).indexedWords) {
            "Should calculate the indexed words excluding stop words"
        }
    }
}