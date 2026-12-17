package hiring.wordcount.io

import hiring.wordcount.io.utils.InputFileValidationUtils
import hiring.wordcount.model.InputString
import java.io.IOException
import java.io.InputStream
import java.io.PrintStream
import java.nio.file.Files
import java.nio.file.Path

private const val INPUT_MAX_LEN: Int = 10_000

/**
 * Responsible for fetching the input strings to count.
 * Supports reading from file or from stdin.
 *
 */
class InputStringFactory(private val stdin: InputStream = System.`in`, private val stdout: PrintStream = System.out) {


	/**
	 * Reads the input string from a file if a valid file to a txt file is provided.
	 * If [sourceFilePath] is null, it interactively asks the user to provide an input string via stdio
	 *
	 * @throws java.io.IOException If a [sourceFilePath] is provided, but it does not point to a valid file
	 */
	fun readInputString(sourceFilePath: Path?): InputString? {

		return if (sourceFilePath != null) {
			// read from file
			readInputStringFromFile(sourceFilePath)
		} else {
			// read from stdin
			readInputStringFromStdin(stdin, stdout)
		}


	}

	/**
	 * Prompts the user for an input string via the given stdin and out
	 */
	private fun readInputStringFromStdin(stdin: InputStream, stdout: PrintStream): InputString? {

		stdout.print("Enter text: ")

		// read from stdin
		val input = try {
			stdin.bufferedReader().use { it.readLine() }
		} catch (e: IOException) {
			println("ERROR while reading from stdin ${e.message}")
			throw e
		}

		// check input, break on no input
		if (input.isNullOrBlank()) return null

		// safety limit on input
		if (input.length > INPUT_MAX_LEN) return null

		return InputString(input)

	}

	/**
	 * Reads from an input file. File contains any number of words distributed onto any number of lines.
	 * example:
	 * ```text
	 * Mary had
	 * a little
	 * lamb
	 * ```
	 */
	private fun readInputStringFromFile(sourceFilePath: Path): InputString {
		// check file exists and is readable
		InputFileValidationUtils.verifyInputFileIsReadable(sourceFilePath)

		// read all lines from the file; ignore blanks and join using a space
		val joinedLines = Files.readAllLines(sourceFilePath)
			.filter { it.isNotBlank() }
			.map { it.trim() }
			.joinToString(separator = " ")

		return InputString(joinedLines)
	}

}
