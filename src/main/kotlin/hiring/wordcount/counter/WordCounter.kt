package hiring.wordcount.counter

import hiring.wordcount.model.InputString
import hiring.wordcount.model.Stopwords

class WordCounter(private val stopwords: Stopwords = Stopwords.EMPTY) {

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

		val initialList = wordDefinition.findAll(words.string).map { it.value }.toList()
		val filteredList = initialList.filter { !stopwords.words.contains(it) }

		return filteredList.size
	}
}
