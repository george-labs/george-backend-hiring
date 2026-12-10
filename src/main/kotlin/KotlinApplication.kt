fun main() {
    print("Enter text: ")
    val text = readln()
    val counter = Counter()
    println("Number of words: " + counter.count(text))
}