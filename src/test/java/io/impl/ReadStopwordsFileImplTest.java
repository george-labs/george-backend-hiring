package io.impl;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ReadStopwordsFileImplTest {

    @ParameterizedTest
    @CsvSource(value = {
            "the",
            "a",
            "on",
            "off"
    })
    void testFileReadOfCorrectStopWords(final String input){
        //GIVEN
        final ReadStopwordsFileImpl readStopwordsFile = new ReadStopwordsFileImpl();

        //WHEN
        final Set<String> stopWords = readStopwordsFile.readFileWithStopWords("/stopwords.txt");

        //THEN
        assertEquals(4, stopWords.size());
        assertTrue(stopWords.contains(input));
    }
}