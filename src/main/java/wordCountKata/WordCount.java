package wordCountKata;

import io.ReadFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class WordCount {

    private static final Pattern WORD_PATTERN = Pattern.compile("[A-Za-z]+");
    private static final String STOPWORDS_TXT = "/stopwords.txt";

    private ReadFile readFile;

    public WordCount(final ReadFile readFile) {
        this.readFile = readFile;
    }

    public int countWord(final String input) {

        if (isInputInvalid(input)) {
            return 0;
        }

        final Matcher matcher = WORD_PATTERN.matcher(input);
        int wordCount = 0;

        final Set<String> stopwords = readFile.readFileWithStopWords(STOPWORDS_TXT);

        while (matcher.find()) {
            if (stopwords.contains(matcher.group().toLowerCase(Locale.ROOT))){
                continue;
            }
            wordCount++;
        }

        return wordCount;
    }

    private static boolean isInputInvalid(final String input) {
        return input == null || input.trim().isEmpty();
    }


}
