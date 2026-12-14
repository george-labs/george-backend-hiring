fun main(args: Array<String>) {

    val stopWordsFilePath = "/home/elis/IdeaProjects/george-backend-hiring/src/main/resources/stopwords.txt"

    val reader = WordReader(args, stopWordsFilePath)
    println(reader.getData())
}

