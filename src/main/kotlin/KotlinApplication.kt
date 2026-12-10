import kotlin.io.path.Path
import kotlin.io.path.readLines

fun main() {
    print("Enter text: ")
    val text = readln()

    val stopWords = Path("stopwords.txt").readLines()

    val counter = Counter()
    println("Number of words: " + counter.count(text, stopWords.map { it.trim() }))
}