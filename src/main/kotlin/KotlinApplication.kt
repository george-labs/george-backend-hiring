import java.io.File
import kotlin.io.path.Path
import kotlin.io.path.readLines

fun main(args: Array<String>) {
    val textFilename = args.getOrNull(0)

    val stopWords = Path("stopwords.txt").readLines()

    val counter = Counter()
    println("Number of words: " + counter.count(text, stopWords.map { it.trim() }))
}

interface TextReader {
    fun readText(): List<String>
}

class FileTextReader(
    private val fileName: String,
) : TextReader {

    override fun readText(): List<String> {
        return File(fileName).readLines()
    }
}

class StdinTextReader : TextReader {
    override fun readText(): List<String> {
        print("Enter text: ")
       return listOf(readln())
    }
}