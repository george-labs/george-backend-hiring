import org.junit.jupiter.api.Test

class KotlinApplicationTest {

    @Test
    fun `create test where text doesn't contain any numerical values`() {

            // GIVEN
            val name = "/home/elis/IdeaProjects/george-backend-hiring/src/main/resources/inputData.txt"

            val filePath = "/home/elis/IdeaProjects/george-backend-hiring/src/main/resources/stopwords.txt"

            // WHEN
            val text = Text(name, filePath )
            val numberOfWords = text.countNumberOfWords()

            // THEN
            assert(numberOfWords == 4)
        }

    @Test
    fun `create test where text contain a number value inside one of the words`() {
            // GIVEN
            val text = "Mary had a little1 lamb"
            val filePath = "/home/elis/IdeaProjects/george-backend-hiring/src/main/resources/stopwords1.txt"

            // WHEN
//            val text = Text("", filePath)
//            val numberOfWords = text.countNumberOfWords()

            // THEN
//            assert(numberOfWords == 2)
    }


    @Test
    fun `create test where text contain a number value inside one of the words and check if outputmessage is correct`() {

            // GIVEN
            val name = "Mary had a little1 lamb"
            val filePath = "/home/elis/IdeaProjects/george-backend-hiring/src/main/resources/stopwords1.txt"

            // WHEN
            val text = Text(name, filePath)

            val observedOutputMessage = text.getOutputMessage()

            val expectedOutputMessage = "Number of words: 2"

            // THEN
            assert(expectedOutputMessage == observedOutputMessage)
        }

    @Test
    fun `create test where text contain a number value inside one of the words and one of the stopwords is not considered`() {

        // GIVEN
        val name = "Mary had A little1 lamb"
        val filePath = "/home/elis/IdeaProjects/george-backend-hiring/src/main/resources/stopwords1.txt"

        // WHEN
        val text = Text(name, filePath)

        val observedOutputMessage = text.getOutputMessage()

        val expectedOutputMessage = "Number of words: 3"

        // THEN
        assert(expectedOutputMessage == observedOutputMessage)
    }
    }