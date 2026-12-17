package hiring.wordcount

import hiring.wordcount.counter.WordCounter
import hiring.wordcount.io.InputStringFactory
import hiring.wordcount.io.StopwordsReader
import hiring.wordcount.model.Stopwords
import java.io.IOException
import java.nio.file.Paths


/**
 * This reads from the commandline and outputs the couned words as given by the user
 */
fun main(vararg args: String) {

	// wip

	// read stopwords file (null if not readable)
	val pathToStopwordsFile = try {
		WordCounter::class.java.getResource("/stopwords.txt")?.let { Paths.get(it.toURI()) }
	} catch (e: IOException) {
		null
	}

	if (pathToStopwordsFile == null) {
		println("Could not read stopwords.txt file. ")
		return
	}

	val stopwords: Stopwords = StopwordsReader().readFromFile(pathToStopwordsFile)
	val wordCounter = WordCounter(stopwords)


	if (args.size > 1) {
		println("ERROR: only zero or one params allowed")
		return
	}

	// if an arg is given, check if it is non blank, then convert to Path
	val pathToFile = if (args.size == 1 && args[0].isNotBlank()) {
		val fileName = args[0]
		Paths.get(fileName)
	} else null

	// read inputstring either from file or from stdin
	val inputString = try {
		InputStringFactory().readInputString(pathToFile)
	} catch (e: IOException) {
		println("ERROR: you provided a file path, but I was not able to read the file '$pathToFile': ${e.message}")
		return
	}

	// user has not entered a string
	if (inputString == null) return

	println("Number of words: ${wordCounter.count(inputString)}")
}
