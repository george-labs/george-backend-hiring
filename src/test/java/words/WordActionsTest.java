package words;

import org.junit.jupiter.api.Test;

import java.util.List;

public class WordActionsTest {

    @Test
    public void testExpectedInput() {
        // Test with valid input
        String input = "Hello world Java Spring";
        List<String> expectedWords = List.of("Hello", "world", "Java", "Spring");
        long expectedCount = 4;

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
        long expectedCount = 2;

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

}