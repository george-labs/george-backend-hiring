import java.io.File
import java.util.*
import kotlin.collections.get

fun main(args: Array<String>) {

    val stopWordsFilePath = "/home/elis/IdeaProjects/george-backend-hiring/src/main/resources/stopwords.txt"

    val reader = WordReader(args, stopWordsFilePath)
    println(reader.getData())
}

pub fn getInputData(filePath, ) {
    try {
        val filePath = args[0]
        val text = Text(args[0], stopWordsFilePath)
        println(text.countNumberOfWords())

    } catch (e: FileNotFoundException) {
        println("The ${args[0]} filepath was incorrect")
    }
    catch (e: IndexOutOfBoundsException) {
        println("The filepath was not given")
        while (scanner.hasNextLine()) {
            val line = scanner.nextLine()
            println(line)
        }
    }
}