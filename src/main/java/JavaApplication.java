import io.ReadFile;
import io.impl.ReadStopwordsFileImpl;
import wordCountKata.WordCount;

import java.util.Scanner;

public class JavaApplication {

    static void main() {
        final Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        final String text = scanner.nextLine();

        final ReadFile readFile = new ReadStopwordsFileImpl();
        final WordCount wordCount = new WordCount(readFile);
        final int numberOfWords = wordCount.countWord(text);

        System.out.println("Number of words: " + numberOfWords);
    }
}
