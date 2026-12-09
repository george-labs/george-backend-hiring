package words;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class CmdLineReader {
    public List<String> readUserInput() {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        return input.isBlank() ? Collections.emptyList() : Arrays.asList(input.trim().split("\\s+"));
    }
}
