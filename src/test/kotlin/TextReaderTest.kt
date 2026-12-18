import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import java.nio.file.Files
import java.nio.file.Path

class TextReaderTest {

    @TempDir
    private lateinit var tempDir: Path

    @Test
    fun `should read the text from the file if provided`() {
        val file = tempDir.resolve("test.txt")
        Files.writeString(file, "Hello World!")
        assertEquals("Hello World!", getText(file)) {
            "Should be able to read the text from the file"
        }
    }

    @Test
    fun `should read the text from the console if filename is not provided`() {
        assertEquals("Hello World!", getText(path = null) {
            "Hello World!"
        }) {
            "Should be able to read the text from the console"
        }
    }
}