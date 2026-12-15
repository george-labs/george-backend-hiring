package io.impl;

import org.jetbrains.annotations.NotNull;
import wordCountKata.WordCount;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

public class ReadStopwordsFileImpl implements io.ReadFile {

    public Set<String> readFileWithStopWords(final String filepath) {
        try (final var stream = WordCount.class.getResourceAsStream(filepath)) {
            if (stream == null) {
                throw new IllegalStateException("stopwords.txt not found");
            }

            return getStopwords(stream);
        } catch (final IOException e) {
            throw new RuntimeException("Problem during reading file");
        }
    }

    @NotNull
    private static Set<String> getStopwords(final InputStream stream) throws IOException {
        return new String(stream.readAllBytes(), StandardCharsets.UTF_8)
                .lines()
                .map(String::trim)
                .map(word -> word.toLowerCase(Locale.ROOT))
                .filter(word -> !word.isEmpty())
                .collect(Collectors.toUnmodifiableSet());
    }
}
