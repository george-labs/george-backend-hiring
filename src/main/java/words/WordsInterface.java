package words;

import java.util.List;

public interface WordsInterface {
    long countWords(List<String> text);
    List<String> words(List<String> text);
}
