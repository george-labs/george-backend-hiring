package hiring.wordcount

import hiring.wordcount.counter.WordCounter
import hiring.wordcount.io.StopwordsReader
import hiring.wordcount.model.InputString
import hiring.wordcount.model.Stopwords
import java.io.IOException
import java.nio.file.Paths


/**
 * This reads from the commandline and outputs the couned words as given by the user
 */
fun main() {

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
