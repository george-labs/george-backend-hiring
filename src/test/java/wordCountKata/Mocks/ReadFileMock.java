package wordCountKata.Mocks;

import io.ReadFile;

import java.util.Set;

public class ReadFileMock  implements ReadFile {

    private Set<String> stopwords;

    public ReadFileMock(final Set<String> stopwords) {
        this.stopwords = stopwords;
    }

    @Override
    public Set<String> readFileWithStopWords(final String filepath) {
        return stopwords;
    }
}
