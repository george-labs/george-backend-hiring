package hiring.wordcount.util

import java.io.IOException
import java.nio.file.Files
import java.nio.file.Path

object StopwordFileUtils {

	internal fun createTempStopwordsFile(tempDir: Path, stopwords: String): Path {
		val stopwordsFilePath = tempDir.resolve("stopwords.txt")

		try {
			Files.createFile(stopwordsFilePath)
			Files.write(stopwordsFilePath, stopwords.toByteArray(Charsets.UTF_8))
		} catch (e: IOException) {
			println("Error while writing temp file for stopwords $stopwordsFilePath: ${e.message}")
			throw e
		}
		return stopwordsFilePath
	}
}
