package hiring.wordcount.io

import hiring.wordcount.util.FileUtils
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import java.nio.file.Path

class InputStringFactoryTest {

	@Test
	fun `test happy path reads words from file`(@TempDir tempDir: Path) {

		val fileContent = """
			this is 
			a test
		""".trimIndent()

		val wordsToCountFilePath = FileUtils.createTempFileWithContent(tempDir, fileContent)

		val inputStringFactory = InputStringFactory()

	}

}
