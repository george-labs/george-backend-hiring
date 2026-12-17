package hiring.wordcount

import hiring.wordcount.counter.WordCounter
import hiring.wordcount.model.InputString
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class WordCounterTest {


	@Test
	fun `test simple multi word sentence`() {
		val wordCounter = WordCounter()
		assertEquals(6, wordCounter.count(InputString("hello world this is a test")))
	}

	@Test
	fun `tests empty string returns 0`() {
		val wordCounter = WordCounter()
		assertEquals(0, wordCounter.count(InputString("")))
	}

	@Test
	fun `tests special chars`() {
		val wordCounter = WordCounter()
		// this is a known limitation in the requirements. we only count a-zA-Z and thus this is counted as 2 words
		assertEquals(2, wordCounter.count(InputString("Hallöle")))
	}

	@Test
	fun `test counts words correctly in multiline strings`() {
		val wordCounter = WordCounter()
		val multiLineStrings = """
			hello world 
			this is a test
		""".trimIndent()

		assertEquals(6, wordCounter.count(InputString(multiLineStrings)))
	}

	@Test
	fun `test consecutive separators are ignored`(){
		val wordCounter = WordCounter()
		assertEquals(2, wordCounter.count(InputString("hello  world")))
		assertEquals(2, wordCounter.count(InputString("hello--world")))
		assertEquals(2, wordCounter.count(InputString("hello,,world")))
	}

	@Test
	fun `test non-space separators are properly considered`(){
		val wordCounter = WordCounter()
		assertEquals(5, wordCounter.count(InputString("hello-world how are you")))
		assertEquals(2, wordCounter.count(InputString("hello,world")))
	}

	@Test
	fun `test emojis are not considered words`(){
		val wordCounter = WordCounter()
		assertEquals(1, wordCounter.count(InputString("hello \uD83D\uDC7B")))
	}

}
