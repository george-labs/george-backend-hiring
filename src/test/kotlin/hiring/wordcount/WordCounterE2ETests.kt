package hiring.wordcount

import hiring.wordcount.counter.WordCounter
import hiring.wordcount.io.StopwordsReader
import hiring.wordcount.model.InputString
import hiring.wordcount.util.FileUtils
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import java.nio.file.Path

class WordCounterE2ETests {

	/**
	 * Test full path from reading a stopwords file, handing it over to the counter and then invoking the counter.
	 * Makes sure stopwords are considered
	 */
	@Test
	fun `wordcount e2e happy path`(@TempDir tempDir: Path) {

		val stopwordsContent = """
			the
			a
			on
			off
		""".trimIndent()

		val stopwordsFile = FileUtils.createTempFileWithContent(tempDir, stopwordsContent)

		val stopwords = StopwordsReader().readFromFile(stopwordsFile)
		val wordCounter = WordCounter(stopwords)

		assertEquals(3, wordCounter.count(InputString("the cat is blue")))

	}


}
