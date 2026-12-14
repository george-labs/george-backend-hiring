import java.util.*

fun main() {
    val scanner = Scanner(System.`in`)
    print("Enter text: ")

    val inputData = scanner.nextLine()

    val text = Text(inputData, "/home/elis/IdeaProjects/george-backend-hiring/src/main/resources/stopwords.txt")
    println(text.countNumberOfWords())
}