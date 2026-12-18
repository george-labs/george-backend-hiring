import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import java.nio.file.Path

class ArgumentParserTest {

    @Test
    fun `should parse the filename correctly`() {
        assertEquals(Path.of("sample.txt"), parseFilename(arrayOf("sample.txt"))) {
            "Should be able to parse the filename"
        }
    }
}