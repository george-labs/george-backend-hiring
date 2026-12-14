import org.junit.jupiter.api.Test

class KotlinApplicationTest {

    @Test
    fun `create test where text doesn't contain any numerical values`() {

        @Test
        fun `should accept a name containing only letters`() {
            // GIVEN
            val name = "Mary had a little lamb"

            // WHEN
            val text = Text(name)
            val numberOfWords = text.countNumberOfWords()

            // THEN
            assert(numberOfWords == 5)
        }
    }

    @Test
    fun `create test where text contain a number value inside one of the words`() {

        @Test
        fun `should accept a name containing only letters`() {
            // GIVEN
            val name = "Mary had a little1 lamb"

            // WHEN
            val text = Text(name)
            val numberOfWords = text.countNumberOfWords()

            // THEN
            assert(numberOfWords == 4)
        }
    }


    @Test
    fun `create test where text contain a number value inside one of the words and check if outputmessage is correct`() {

            // GIVEN
            val name = "Mary had a little1 lamb"

            // WHEN
            val text = Text(name)

            val getOutputMessage = text.getOutputMessage()

            // THEN
            assert("Number of words: 4" == getOutputMessage)
        }
    }