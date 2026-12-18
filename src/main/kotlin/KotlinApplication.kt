import WordCounter.count
import java.io.IOException
import java.nio.file.Files
import java.nio.file.Path
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale
import kotlin.system.exitProcess

val stopWordsPath: Path = Path.of("src/main/resources/stop-words.txt")

fun main(args: Array<String>) {
    val text = getText(parseFilename(args)) { readln() }
    println(prepareResults(count(text, loadStopWords(stopWordsPath))))
}

fun prepareResults(wordCountResult: WordCountResult): String {
    val formatter = DecimalFormat("0.##", DecimalFormatSymbols(Locale.US))
    return "Number of words: ${wordCountResult.wordCount}, unique: ${wordCountResult.uniqueWordCount}; average word length: ${formatter.format(wordCountResult.averageWordLength)} characters"
}

fun loadStopWords(path: Path): List<String> {
    try {
        return Files.readAllLines(path)
    } catch (e: IOException) {
        System.err.println("Unable to load stop words. error: ${e.message}")
        exitProcess(1)
    }
}

fun parseArgs(args: Array<String>): Arguments {
    TODO()
}

internal fun parseIndexArg(args: Array<String>): Boolean {
    TODO()
}

internal fun parseFilename(args: Array<String>): Path? {
    require(args.size <= 1) { "Invalid number of arguments: ${args.size}" }

    val filename = args.firstOrNull() ?: return null

    if (filename.isEmpty()) {
        throw IllegalArgumentException("Invalid filename: $filename")
    } else {
        return Path.of(filename)
    }
}

fun getText(path: Path? = null, readConsole: () -> String = ::readln): String {
    print("Enter text: ")
    return if (path != null) Files.readString(path) else readConsole()
}

data class Arguments(
    val fileName: Path? = null,
    val indexEnabled: Boolean = false,
)