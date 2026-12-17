package hiring.wordcount

import hiring.wordcount.model.InputString

class WordCounter {

	private val wordDefinition = "([a-zA-Z]+)".toRegex()

	/**
	 * This returns the number of words found in the given input string.
	 * Words are considered to be any consecutive chars matching a-zA-Z.
	 * All other chars are considered to separate words.
	 *
	 * Multiline strings are supported.
	 * Returns 0 on empty or blank input.
	 */
	fun count(words: InputString): Int {
		if (words.string.isBlank()) return 0

		return wordDefinition.findAll(words.string).count()
	}
}
