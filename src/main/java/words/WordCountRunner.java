package words;

import java.util.List;

public class WordCountRunner implements TaskRunner {
    @Override
    public void run() {
        WordsInterface wordCounter = new WordsActions(Configuration.getInstance());
        CmdLineReader cmdLineReader = new CmdLineReader();
        System.out.print("Enter text: ");
        List<String> words = cmdLineReader.readUserInput();
        long count = wordCounter.countWords(words);
        System.out.println("Number of words: " + count);
    }
}
