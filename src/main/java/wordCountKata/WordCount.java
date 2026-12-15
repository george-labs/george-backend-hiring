package wordCountKata;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WordCount {

    private static final Pattern WORD_PATTERN = Pattern.compile("[A-Za-z]+");

    public int countWord(final String input){

        if(isInputInvalid(input)){
            return 0;
        }

        final Matcher matcher = WORD_PATTERN.matcher(input);
        int wordCount = 0;

        while (matcher.find()) {
            wordCount++;
        }

        return wordCount;
    }

    private static boolean isInputInvalid(final String input) {
        return input == null || input.trim().isEmpty();
    }
}
