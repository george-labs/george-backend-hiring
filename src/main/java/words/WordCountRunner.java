package words;

import java.util.List;

public class WordCountRunner implements TaskRunner {
    @Override
    public void run() {
        WordsInterface wordCounter = new WordsActions();
        CmdLineReader cmdLineReader = new CmdLineReader();
        System.out.println("Please enter a list of words separated by spaces:");
        List<String> words = cmdLineReader.readUserInput();
        List<String> wordsList = wordCounter.words(words);
        System.out.println("You entered following words that are stretches of letters (a-z,A-Z): " + String.join(" ", wordsList));
        long count = wordCounter.countWords(words);
        System.out.println("Number of words: " + count);
    }
}
