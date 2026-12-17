package hiring.wordcount

import hiring.wordcount.counter.WordCounter
import hiring.wordcount.io.InputStringFactory
import hiring.wordcount.io.StopwordsReader
import hiring.wordcount.model.InputString
import hiring.wordcount.util.FileUtils
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertNotNull
import org.junit.jupiter.api.io.TempDir
import java.nio.file.Path

class WordCounterE2ETests {

	/**
	 * Test full path from reading a stopwords file, handing it over to the counter and then invoking the counter.
	 * Makes sure stopwords are considered
	 */
	@Test
	fun `wordcount e2e happy path with stopwords`(@TempDir tempDir: Path) {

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

	@Test
	fun `wordcount e2e happy path with stopwords read from file `(@TempDir tempDir: Path) {

		val stopwordsContent = """
			the
			a
			on
			off
		""".trimIndent()
		val stopwordsFile = FileUtils.createTempFileWithContent(tempDir, stopwordsContent, fileName = "stopwords.txt")
		val stopwords = StopwordsReader().readFromFile(stopwordsFile)

		// this tests reads the input string from a file
		val wordCounterInputContent = """
			the nice cat
			is blue today
		""".trimIndent()
		val wordsInputFile = FileUtils.createTempFileWithContent(tempDir, wordCounterInputContent, fileName = "words-to-count.txt")
		val inputString = InputStringFactory().readInputString(wordsInputFile)

		assertNotNull(inputString, "there was a problem reading the input strings from the file")

		val wordCounter = WordCounter(stopwords)

		assertEquals(5, wordCounter.count(inputString))
	}

}
