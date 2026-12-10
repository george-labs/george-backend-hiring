import java.io.InputStream

class StdinTextReader(val stream: InputStream) : TextReader {
    override fun readText(): List<String> {
       return listOf(stream.bufferedReader().readLine())
    }
}