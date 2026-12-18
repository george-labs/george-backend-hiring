import WordCounter.count
import java.io.IOException
import java.nio.file.Files
import java.nio.file.Path
import kotlin.system.exitProcess

val stopWordsPath: Path = Path.of("src/main/resources/stop-words.txt")

fun main(args: Array<String>) {
    print("Enter text:")
    val text = readln()
    println("Number of words: ${count(text, loadStopWords(stopWordsPath))}")
}

fun loadStopWords(path: Path): List<String> {
    try {
        return Files.readAllLines(path)
    } catch (e: IOException) {
        System.err.println("Unable to load stop words. error: ${e.message}")
        exitProcess(1)
    }
}