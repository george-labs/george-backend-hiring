import WordCounter.count

fun main(args: Array<String>) {
    print("Enter text:")
    val text = readln()
    println("Number of words: ${count(text, loadStopWords())}")
}

fun loadStopWords(): List<String> {
    TODO()
}