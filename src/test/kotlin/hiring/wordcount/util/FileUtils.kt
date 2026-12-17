package hiring.wordcount.util

import java.io.IOException
import java.nio.file.Files
import java.nio.file.Path

object FileUtils {

	internal fun createTempFileWithContent(tempDir: Path, fileContent: String, fileName: String = "stopwords.txt"): Path {
		val targetFilePath = tempDir.resolve(fileName)

		try {
			Files.createFile(targetFilePath)
			Files.write(targetFilePath, fileContent.toByteArray(Charsets.UTF_8))
		} catch (e: IOException) {
			println("Error while writing temp file $targetFilePath: ${e.message}")
			throw e
		}
		return targetFilePath
	}
}
