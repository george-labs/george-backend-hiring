package hiring.wordcount.io.utils

import java.io.FileNotFoundException
import java.io.IOException
import java.nio.file.Files
import java.nio.file.Path

object InputFileValidationUtils {


	/**
	 * This validates that the given path exists, is a file and is readable.
	 * @throws IOException if path does not point to a file or file is not readable
	 * @throws FileNotFoundException if path does not point to a valid file or directory
	 */
	internal fun verifyInputFileIsReadable(pathToFile: Path) {
		// check file exists and is readable
		if (!Files.exists(pathToFile)) throw FileNotFoundException(pathToFile.toString())
		if (!Files.isRegularFile(pathToFile)) throw IOException("Path does not point to a file!")
		if (!Files.isReadable(pathToFile)) throw IOException("File  is not readable!")
	}
}
