import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class StdinTextReaderTest {

    val stdinTextReader = StdinTextReader("Mary had a little lamb".byteInputStream())

    @Test
    fun `reading text from the file`() {
        val readText = stdinTextReader.readText()[0]
        assertEquals("Mary had a little lamb", readText)
    }

}