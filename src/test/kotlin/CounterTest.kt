import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class CounterTest {

    val counter = Counter()
    val stopWords = listOf("The", "a")

    @Test
    fun `count words from text containing only letters`() {
        val text = listOf("Mary had a little lamp")
        assertEquals(4, counter.count(text, stopWords))
    }

    @Test
    fun `count words from empty text should return 0`() {
        val text = listOf("")
        assertEquals(0, counter.count(text, stopWords))
    }

    @Test
    fun `count words from text with only spaces should return 0`() {
        val text = listOf("   ")
        assertEquals(0, counter.count(text, stopWords))
    }

    @Test
    fun `should not count words that are numbers`() {
        val text = listOf("Mary had 1 little lamb")
        assertEquals(4, counter.count(text, stopWords))
    }

    @Test
    fun `should not count words that contain numbers`() {
        val text = listOf("Mary ha2d little lamb")
        assertEquals(3, counter.count(text, stopWords))
    }

    @Test
    fun `should not count words that contain special chars`() {
        val text = listOf("Mary ha?d little lamb")
        assertEquals(3, counter.count(text, stopWords))
    }

    @Test
    fun `count words except stop words - case-insensitive - upper-case`() {
        val text = listOf("Mary had A little lamb")
        assertEquals(4, counter.count(text, stopWords))
    }

    @Test
    fun `count words except stop words - case-insensitive - lower-case`() {
        val text = listOf("Mary had a little lamb")
        assertEquals(4, counter.count(text, stopWords))
    }

    @Test
    fun `count words from file with multiple lines`() {
        val text = listOf("Mary had", "a little", "lamb")
        assertEquals(4, counter.count(text, stopWords))
    }

}