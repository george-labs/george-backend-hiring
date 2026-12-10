class StdinTextReader : TextReader {
    override fun readText(): List<String> {
       return listOf(readln())
    }
}