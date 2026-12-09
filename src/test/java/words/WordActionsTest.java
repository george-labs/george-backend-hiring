package words;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class WordActionsTest {

    @Test
    public void testExpectedInput() {
        // Test with valid input
        String input = "Hello world Java Spring";
        List<String> expectedWords = List.of("Hello", "world", "Java", "Spring");
        long expectedCount = expectedWords.size();

        WordsInterface wordCounter = new WordsActions();
        List<String> wordsList = wordCounter.words(expectedWords);
        long count = wordCounter.countWords(expectedWords);

        assert wordsList.equals(expectedWords) : "Expected words do not match";
        assert count == expectedCount : "Expected count does not match";
    }

    @Test
    public void testInputWithNumbersAndSymbols() {
        // Test with input containing numbers and symbols
        String input = "Hello 123 world! Java @Spring";
        List<String> expectedWords = List.of("Hello", "Java");
        long expectedCount = expectedWords.size();

        WordsInterface wordCounter = new WordsActions();
        List<String> wordsList = wordCounter.words(List.of(input.split("\\s+")));
        long count = wordCounter.countWords(List.of(input.split("\\s+")));

        assert wordsList.equals(expectedWords) : "Expected words do not match";
        assert count == expectedCount : "Expected count does not match";
    }

    @Test
    public void testEmptyInput() {
        // Test with empty input
        String input = "";
        List<String> expectedWords = List.of();
        long expectedCount = 0;

        WordsInterface wordCounter = new WordsActions();
        List<String> wordsList = wordCounter.words(List.of(input.split("\\s+")));
        long count = wordCounter.countWords(List.of(input.split("\\s+")));

        assert wordsList.equals(expectedWords) : "Expected words do not match";
        assert count == expectedCount : "Expected count does not match";
    }

    @Test
    public void testInputWithStopwords() {
        // Test with input containing stopwords
        String input = "Hello the world and Java";
        List<String> expectedWords = List.of("Hello", "world", "and", "Java");
        long expectedCount = expectedWords.size();

        Configuration config = Configuration.getInstance();
        WordsInterface wordCounter = new WordsActions(config);
        List<String> wordsList = wordCounter.words(List.of(input.split("\\s+")));
        long count = wordCounter.countWords(List.of(input.split("\\s+")));

        assert wordsList.equals(expectedWords) : "Expected words do not match";
        assert count == expectedCount : "Expected count does not match";
    }

    @Test
    public void testInputWithStopwordsAllStopwords() {
        // Test with input containing only stopwords
        String input = "the a off";
        List<String> expectedWords = List.of();
        long expectedCount = 0;

        Configuration config = Configuration.getInstance();
        WordsInterface wordCounter = new WordsActions(config);
        List<String> wordsList = wordCounter.words(List.of(input.split("\\s+")));
        long count = wordCounter.countWords(List.of(input.split("\\s+")));

        assert wordsList.equals(expectedWords) : "Expected words do not match";
        assert count == expectedCount : "Expected count does not match";
    }

    @Test
    public void testStopwordsFile() {
        // Test with stopwords file
        assertDoesNotThrow(Configuration::getInstance);
    }

}