import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class CounterTest {

    val counter = Counter()
    val stopWords = listOf("The", "a")

    @Test
    fun `count words from text containing only letters`() {
        val text = "Mary had a little lamp"
        assertEquals(4, counter.count(text, stopWords))
    }

    @Test
    fun `count words from empty text should return 0`() {
        val text = ""
        assertEquals(0, counter.count(text, stopWords))
    }

    @Test
    fun `count words from text with only spaces should return 0`() {
        val text = "   "
        assertEquals(0, counter.count(text, stopWords))
    }

    @Test
    fun `should not count words that are numbers`() {
        val text = "Mary had 1 little lamp"
        assertEquals(4, counter.count(text, stopWords))
    }

    @Test
    fun `should not count words that contain numbers`() {
        val text = "Mary ha2d little lamp"
        assertEquals(3, counter.count(text, stopWords))
    }

    @Test
    fun `should not count words that contain special chars`() {
        val text = "Mary ha?d little lamp"
        assertEquals(3, counter.count(text, stopWords))
    }

    @Test
    fun `count words except stop words - case-insensitive - upper-case`() {
        val text = "Mary had A little lamp"
        assertEquals(4, counter.count(text, stopWords))
    }

    @Test
    fun `count words except stop words - case-insensitive - lower-case`() {
        val text = "Mary had a little lamp"
        assertEquals(4, counter.count(text, stopWords))
    }
}