package io;

import wordCountKata.WordCount;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

public class ReadFile {

    public Set<String> readFileWithStopWords(final String filepath) {
        try (final var stream = WordCount.class.getResourceAsStream(filepath)) {
            if (stream == null) {
                throw new IllegalStateException("stopwords.txt not found");
            }

            return new String(stream.readAllBytes(), StandardCharsets.UTF_8)
                    .lines()
                    .map(String::trim)
                    .map(word ->word.toLowerCase(Locale.ROOT))
                    .filter(word -> !word.isEmpty())
                    .collect(Collectors.toUnmodifiableSet());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
