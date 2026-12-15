import wordCountKata.WordCount;

import java.util.Scanner;

public class JavaApplication {

    static void main() {
        final Scanner scanner = new Scanner(System.in);
        System.out.println("Enter text:") ;
        final String text = scanner.nextLine();

        final WordCount wordCount = new WordCount();
        final int numberOfWords = wordCount.countWord(text);

        System.out.println("Number of words: " + numberOfWords);
    }
}
