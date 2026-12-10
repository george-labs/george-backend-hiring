import kotlin.io.path.Path
import kotlin.io.path.readLines

fun main(args: Array<String>) {
    val fileName = args.getOrNull(0)
    val textReader : TextReader = fileName?.let { FileTextReader(it) } ?: StdinTextReader()
    if (textReader is StdinTextReader) print("Enter text: ")

    val text = textReader.readText()
    val stopWords = Path("src/main/resources/stopwords.txt").readLines()

    val counter = Counter()
    println("Number of words: " + counter.count(text, stopWords.map { it.trim() }))
}