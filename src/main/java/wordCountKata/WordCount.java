package wordCountKata;

public class WordCount {
    public int countWord(final String input){
        final String[] words = input.split("\\s+");
        final int wordCount = words.length;
        return wordCount;
    }
}
