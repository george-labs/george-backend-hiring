package wordCountKata;

import io.ReadFile;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import wordCountKata.Mocks.ReadFileMock;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class WordCountTest {

    @Test
    void testWordCountWithEmptyText() {
        //GIVEN
        final ReadFile readFile = new ReadFileMock(Set.of(""));
        final WordCount wordCount = new WordCount(readFile);
        final String input = "";

        //WHEN
        final int result = wordCount.countWord(input);

        //THEN
        assertEquals(0, result);
    }

    @ParameterizedTest
    @CsvSource(value = {
            "'Mary had a little lamb', 4",
            "'Have you tried turning it on and off again?', 7",
            "'The world is watching me', 4"
    })
    void testWordCountWithSentenceWithStopWord(final String input, final int expected) {
        //GIVEN
        final ReadFile readFile = new ReadFileMock(Set.of("the", "a", "on", "off"));

        final WordCount wordCount = new WordCount(readFile);

        //WHEN
        final int result = wordCount.countWord(input);

        //THEN
        assertEquals(expected, result);
    }

    @Test
    void testWordCountWithEmptySpace() {
        //GIVEN
        final ReadFile readFile = new ReadFileMock(Set.of(""));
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
        final ReadFile readFile = new ReadFileMock(Set.of(""));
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
        final ReadFile readFile = new ReadFileMock(Set.of(""));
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
        final ReadFile readFile = new ReadFileMock(Set.of(""));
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
        final ReadFile readFile = new ReadFileMock(Set.of(""));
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
        final ReadFile readFile = new ReadFileMock(Set.of(""));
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
        final ReadFile readFile = new ReadFileMock(Set.of(""));
        final WordCount wordCount = new WordCount(readFile);
        final String input = null;

        //WHEN
        final int result = wordCount.countWord(input);

        //THEN
        assertEquals(0, result);
    }


}