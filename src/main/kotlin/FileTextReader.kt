import java.io.File

class FileTextReader(
    private val fileName: String,
) : TextReader {

    override fun readText(): List<String> {
        if (fileName.isBlank() || fileName.isEmpty()) return emptyList()
        val fileText = File(fileName)
        return if (fileText.exists()) fileText.readLines() else emptyList()
    }
}