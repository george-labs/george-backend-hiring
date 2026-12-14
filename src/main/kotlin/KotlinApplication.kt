import java.util.*

fun main() {
    val scanner = Scanner(System.`in`)
    print("Enter text: ")

    val inputData = scanner.nextLine()
    val filePath = "/home/elis/IdeaProjects/george-backend-hiring/src/main/resources/stopwords.txt"

    val text = Text(inputData, filePath)
    println(text.countNumberOfWords())
}