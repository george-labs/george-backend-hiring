package words;

import java.nio.file.Path;
import java.util.List;

public class WordCountRunner implements TaskRunner {

    private final String filePath;

    public WordCountRunner () {
        this.filePath = null;
    }

    public WordCountRunner(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public void run() {
        ReadInput readInput;
        if (filePath != null) {
            readInput = new FileReader(Path.of(filePath));
        } else {
            readInput = new CmdLineReader();
        }
        readWords(readInput);
    }


    private void readWords(ReadInput readInput) {
        System.out.print("Enter text: ");
        List<String> words = readInput.readUserInput();
        WordsInterface wordCounter = new WordsActions(Configuration.getInstance());
        long count = wordCounter.countWords(words);
        System.out.println("Number of words: " + count);
    }
}
