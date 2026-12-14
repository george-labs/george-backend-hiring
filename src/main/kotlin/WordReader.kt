import com.sun.tools.javac.tree.TreeInfo.args
import java.io.FileNotFoundException

class WordReader(args: Array<String>, stopWordsFilePath: String ) {

     fun getData(): String{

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