package hiring.wordcount.model


/**
 * Represents a set of words that should not be counted.
 */
@JvmInline
value class Stopwords(val words: Set<String>) {

	companion object {
		val EMPTY = Stopwords(setOf())
	}


	val size: Int get() = words.size
}
