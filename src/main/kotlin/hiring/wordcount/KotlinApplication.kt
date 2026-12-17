package hiring.wordcount

import hiring.wordcount.io.StopwordsReader
import hiring.wordcount.model.InputString
import hiring.wordcount.model.Stopwords
import java.io.IOException
import java.nio.file.Paths

const val INPUT_MAX_LEN: Int = 10_000

/**
 * This reads from the commandline and outputs the couned words as given by the user
 */
fun main() {

	print("Enter text: ")

	// read from stdin
	val input = try {
		readln()
	} catch (e: Exception) {
		println("ERROR while reading stdin ${e.message}")
		return
	}

	// check input, break on no input
	if (input.isBlank()) return

	// safety limit on input
	if (input.length > INPUT_MAX_LEN) return

	// read stopwords file (null if not readable)
	val pathToStopwordsFile = try {
		WordCounter::class.java.getResource("/stopwords.txt")?.let { Paths.get(it.toURI()) }
	} catch (e: IOException ) {
		null
	}

	if (pathToStopwordsFile == null) {
		println("Could not read stopwords.txt file. ")
		return
	}


	val stopwords: Stopwords = StopwordsReader().readFromFile(pathToStopwordsFile)

	val wordCounter = WordCounter(stopwords)
	println("Number of words: ${wordCounter.count(InputString(input))}")
}
