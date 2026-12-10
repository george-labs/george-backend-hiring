import kotlin.io.path.Path
import kotlin.io.path.readLines

fun main(args: Array<String>) {
    val fileName = args.getOrNull(0)
    val textReader : TextReader = fileName?.let { FileTextReader(it) } ?: StdinTextReader()
    if (textReader is StdinTextReader) print("Enter text: ")

    val text = textReader.readText()
    val stopWords = FileTextReader::class.java.getResourceAsStream("/stopwords.txt")
        ?.bufferedReader()?.use { it.readLines() } ?: error("Could not find stopwords.txt")

    val counter = Counter()
    println("Number of words: " + counter.count(text, stopWords.map { it.trim() }))
}