import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import java.nio.file.Files
import java.nio.file.Path

class LoadStopWordsTest {

    @TempDir
    private lateinit var tempDir: Path

    @Test
    fun `should load the stop words with having one word per line in the file`() {
        val file = tempDir.resolve("test.txt")
        Files.writeString(file, "the\na\non\noff")
        assertEquals(listOf("the", "a", "on", "off"), loadStopWords(file)) {
            "We should load one word per line in the file"
        }
    }
}