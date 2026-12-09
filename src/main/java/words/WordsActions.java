package words;

import java.util.List;

public class WordsActions implements WordsInterface {

    private Configuration config;

    public  WordsActions() {}

    public WordsActions(Configuration config) {
        this.config = config;
    }

    @Override
    public long countWords(List<String> text) {
        return words(text).size();
    }

    @Override
    public List<String> words(List<String> text) {
        return text.stream().filter(word -> word.matches("[a-zA-Z]+")
                && (config==null || !config.getStopwords().contains(word))).toList();
    }

}
