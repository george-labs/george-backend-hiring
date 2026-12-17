package hiring.wordcount

import hiring.wordcount.model.InputString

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


	val wordCounter = WordCounter()
	println("Number of words: ${wordCounter.count(InputString(input))}")
}
