package hiring.wordcount.io

import hiring.wordcount.counter.WordCounter
import hiring.wordcount.io.utils.InputFileValidationUtils
import hiring.wordcount.model.InputString
import hiring.wordcount.model.Stopwords
import java.io.IOException
import java.nio.file.Files
import java.nio.file.Path

/**
 * Responsible for accessing the stopwords file.
 *
 */
class StopwordsReader {

	/**
	 * Reads stopwords from a file. File must contain exactly one word per line.
	 * Files with multiple words per line are rejected
	 *
	 * @throws java.io.IOException in case a file is rejected
	 */
	fun readFromFile(pathToFile: Path): Stopwords {
		InputFileValidationUtils.verifyInputFileIsReadable(pathToFile)

		val linesFromFile = Files.readAllLines(pathToFile).filter { it.isNotBlank() }.map { it.trim() }

		// check if file content is valid. no more than one word per line
		val wordCounter = WordCounter()
		for ([index, line] in linesFromFile.withIndex()) {
			if (wordCounter.count(InputString(line.trim())) != 1) {
				// line does not contain exactly one word. this marks an invalid file
				throw IOException("Stopwords file contains an invalid line. Check line ${index + 1}")
			}
		}

		return Stopwords(linesFromFile.toSet())
	}

}
