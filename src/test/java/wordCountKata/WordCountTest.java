package wordCountKata;

import io.ReadFile;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class WordCountTest {

    final ReadFile readFile = new ReadFile();
    
    @Test
    void testWordCountWithEmptyText() {
        //GIVEN
        final WordCount wordCount = new WordCount(readFile);
        final String input = "";

        //WHEN
        final int result = wordCount.countWord(input);

        //THEN
        assertEquals(0, result);
    }

    @Test
    void testWordCountWithSentenceWithStopWord() {
        //GIVEN
        final WordCount wordCount = new WordCount(readFile);
        final String input = "Mary had a little lamb";

        //WHEN
        final int result = wordCount.countWord(input);

        //THEN
        assertEquals(4, result);
    }

    @Test
    void testWordCountWithEmptySpace() {
        //GIVEN
        final WordCount wordCount = new WordCount(readFile);
        final String input = " ";

        //WHEN
        final int result = wordCount.countWord(input);

        //THEN
        assertEquals(0, result);
    }

    @Test
    void testWordCountWithSentenceWithoutSpaces() {
        //GIVEN
        final WordCount wordCount = new WordCount(readFile);
        final String input = "Maryhadalittlelamb";

        //WHEN
        final int result = wordCount.countWord(input);

        //THEN
        assertEquals(1, result);
    }

    @Test
    void testWordCountWithSentenceWithTwoWords() {
        //GIVEN
        final WordCount wordCount = new WordCount(readFile);
        final String input = "Two words";

        //WHEN
        final int result = wordCount.countWord(input);

        //THEN
        assertEquals(2, result);
    }

    @Test
    void testWordCountWithSentenceWithNumberInText() {
        //GIVEN
        final WordCount wordCount = new WordCount(readFile);
        final String input = "1 2 3 4 5";

        //WHEN
        final int result = wordCount.countWord(input);

        //THEN
        assertEquals(0, result);
    }

    @Test
    void testWordCountWithNumberInSentence() {
        //GIVEN
        final WordCount wordCount = new WordCount(readFile);
        final String input = "Mary had 1 lamb";

        //WHEN
        final int result = wordCount.countWord(input);

        //THEN
        assertEquals(3, result);
    }

    @Test
    void testWordCountWithSpecialCharacters() {
        //GIVEN
        final WordCount wordCount = new WordCount(readFile);
        final String input = "!@#$%^&*()";

        //WHEN
        final int result = wordCount.countWord(input);

        //THEN
        assertEquals(0, result);
    }

    @Test
    void testWordCountWithNull() {
        //GIVEN
        final WordCount wordCount = new WordCount(readFile);
        final String input = null;

        //WHEN
        final int result = wordCount.countWord(input);

        //THEN
        assertEquals(0, result);
    }

}