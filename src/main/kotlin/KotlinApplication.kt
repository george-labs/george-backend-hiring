import java.util.*

fun main(args: Array<String>) {
    val scanner = Scanner(System.`in`)
    print("Enter text: ")

    val inputData = scanner.nextLine()

    val text = Text(inputData)
    println(text.countNumberOfWords())
}