package hiring.wordcount.io

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.io.TempDir
import java.io.FileNotFoundException
import java.io.IOException
import java.nio.file.Files
import java.nio.file.Path

class StopwordsReaderTest {

	@Test
	fun `read simple stopwords from file`(@TempDir tempDir: Path) {

		val stopwordsString = """
			the
			a
			on
			off
		""".trimIndent()

		// store the stopwords in a file and return the path to the file
		val stopwordsFilePath = createTempStopwordsFile(tempDir, stopwordsString)

		val stopwords = StopwordsReader().readFromFile(stopwordsFilePath)

		assertEquals(4, stopwords.size)
		assertTrue(stopwords.words.containsAll(setOf("the", "a", "on", "off")))
	}

	@Test
	fun `read empty stopwords file`(@TempDir tempDir: Path) {
		val stopwordsFilePath = createTempStopwordsFile(tempDir, "")

		val stopwords = StopwordsReader().readFromFile(stopwordsFilePath)

		assertEquals(0, stopwords.size)
	}

	@Test
	fun `read nonexistent stopwords file`(@TempDir tempDir: Path) {
		assertThrows<FileNotFoundException> {
			StopwordsReader().readFromFile(tempDir.resolve("nonexistent"))
		}
	}

	@Test
	fun `read stopwords file containing invalid lines`(@TempDir tempDir: Path) {

		// requirements say, each line contains only ONE word. so more than one word per line is invalid
		val stopwordsString = """
			the a
			on
			off
		""".trimIndent()

		// store the stopwords in a file and return the path to the file
		val stopwordsFilePath = createTempStopwordsFile(tempDir, stopwordsString)

		assertThrows<IOException> {
			StopwordsReader().readFromFile(stopwordsFilePath)
		}
	}

	@Test
	fun `read stopwords file must ignore empty or blank lines`(@TempDir tempDir: Path) {

		// stopwords file with empty lines. should work
		// NOTE: line 4 contains a space. do not remove!
		val stopwordsString = """
			the
			a
			
			 
			on
			off
		""".trimIndent()

		// store the stopwords in a file and return the path to the file
		val stopwordsFilePath = createTempStopwordsFile(tempDir, stopwordsString)

		val stopwords = StopwordsReader().readFromFile(stopwordsFilePath)

		assertEquals(4, stopwords.size)
		assertTrue(stopwords.words.containsAll(setOf("the", "a", "on", "off")))
	}


	private fun createTempStopwordsFile(tempDir: Path, stopwords: String): Path {
		val stopwordsFilePath = tempDir.resolve("stopwords.txt")

		try {
			Files.createFile(stopwordsFilePath)
			Files.write(stopwordsFilePath, stopwords.toByteArray(Charsets.UTF_8))
		} catch (e: IOException) {
			println("Error while writing temp file for stopwords $stopwordsFilePath: ${e.message}")
			throw e
		}
		return stopwordsFilePath
	}
}
