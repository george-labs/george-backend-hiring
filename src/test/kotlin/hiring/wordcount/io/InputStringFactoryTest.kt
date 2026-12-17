package hiring.wordcount.io

import hiring.wordcount.model.InputString
import hiring.wordcount.util.FileUtils
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertNotNull
import org.junit.jupiter.api.assertNull
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.io.TempDir
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.io.PrintStream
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

		val inputStringFromFile = inputStringFactory.readInputString(wordsToCountFilePath)

		assertNotNull(inputStringFromFile, "was not able to read the input from file.")
		assertTrue(!inputStringFromFile.string.contains("\n"))
	}

	@Test
	fun `empty file should return empty string`(@TempDir tempDir: Path) {
		val fileContent = ""

		val wordsToCountFilePath = FileUtils.createTempFileWithContent(tempDir, fileContent)

		val inputStringFactory = InputStringFactory()

		val inputStringFromFile = inputStringFactory.readInputString(wordsToCountFilePath)

		assertNotNull(inputStringFromFile, "was not able to read the input from file.")
		inputStringFromFile as InputString // smart cast
		assertTrue(inputStringFromFile.string.isEmpty(), "inputString must be empty on empty file")
	}

	@Test
	fun `whitespace-only file should return empty string`(@TempDir tempDir: Path) {
		val fileContent = """
			 
			 
		""".trimIndent()

		val wordsToCountFilePath = FileUtils.createTempFileWithContent(tempDir, fileContent)

		val inputStringFactory = InputStringFactory()

		val inputStringFromFile = inputStringFactory.readInputString(wordsToCountFilePath)

		assertNotNull(inputStringFromFile, "was not able to read the input from file.")
		assertTrue(inputStringFromFile.string.isEmpty(), "inputString must be empty on file containing only whitespace")
	}

	@Test
	fun `test non-existing file`(@TempDir tempDir: Path) {

		assertThrows<IOException> {
			InputStringFactory().readInputString(tempDir.resolve("nonexistent.txt"))
		}
	}

	/**
	 * Creates a factory whose stdin delivers [input] and whose stdout is captured
	 * in the returned [ByteArrayOutputStream].
	 */
	private fun factoryWith(input: String): Pair<InputStringFactory, ByteArrayOutputStream> {
		val stdin = ByteArrayInputStream(input.toByteArray(Charsets.UTF_8))
		val captured = ByteArrayOutputStream()
		val stdout = PrintStream(captured, true, Charsets.UTF_8)
		return InputStringFactory(stdin, stdout) to captured
	}

	@Test
	fun `test happy path via stdin`() {
		val [factory, captured] = factoryWith("Mary had a little lamb\n")

		val result = factory.readInputString(null)

		assertEquals("Enter text: ", captured.toString(Charsets.UTF_8))
		assertNotNull(result, "was not able to read the input from stdin.")
		assertEquals("Mary had a little lamb", result!!.string)
	}

	@Test
	fun `blank stdin line returns null`() {
		val [factory, _] = factoryWith("   \n")

		assertNull(factory.readInputString(null))
	}

	@Test
	fun `input longer than limit returns null`() {
		val [factory, _] = factoryWith("a".repeat(10_001) + "\n")

		assertNull(factory.readInputString(null))
	}

	@Test
	fun `closed stdin without any line returns null`() {
		val [factory, _] = factoryWith("")

		assertNull(factory.readInputString(null))
	}

}
