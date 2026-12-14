import java.io.File
import java.io.FileNotFoundException
import java.util.*

class WordReader(val args: Array<String>, val stopWordsFilePath: String ) {

    fun getData(): String {

        val scanner = Scanner(System.`in`)
        return try {
            val filePath = args[0]
            val file = File(filePath)
            if(!file.exists()) throw FileNotFoundException()
            val text = Text(filePath = filePath, stopWordsFilePath = stopWordsFilePath, inputData = "")
            text.getOutputMessage()
        } catch (e: FileNotFoundException) {
            "The ${args[0]} filepath was incorrect"
        } catch (e: IndexOutOfBoundsException) {
            println("The filepath was not given")
            println("Enter text: ")
            val inputData = scanner.nextLine()
            val text = Text(filePath = "", stopWordsFilePath = stopWordsFilePath, inputData = inputData)
            text.getOutputMessage()
        } catch (e: Exception) {
            "${e.message}"
        }
    }
}