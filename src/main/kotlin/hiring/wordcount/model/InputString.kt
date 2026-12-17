package hiring.wordcount.model

/**
 * Encapsulates an input from a user containing a raw string of words to be counted. can be single- or multi-line.
 */
@JvmInline
value class InputString(val string: String)
