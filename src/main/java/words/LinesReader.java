package words;

import java.io.InputStream;
import java.util.*;

public class LinesReader {

    public List<String> readUserInput(InputStream inputStream) {
        Scanner scanner = new Scanner(inputStream);
        List<String> words = new ArrayList<>();
        do {
            String input = scanner.nextLine();
            words.add(input);
        } while (!scanner.hasNextLine());

//        return input.isBlank() ? Collections.emptyList() : Arrays.asList(input.trim().split("\\s+"));
    }
}
