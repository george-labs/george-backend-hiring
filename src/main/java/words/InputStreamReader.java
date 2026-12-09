package words;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class InputStreamReader {
    public List<String> readUserInput(InputStream inputStream) {
        List<String> lines = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new java.io.InputStreamReader(inputStream, StandardCharsets.UTF_8));
        String line;
        while ((line = readUserInputOneLine(reader)) != null) {
            lines.addAll(wordsFromLine(line));
        }
        return lines;
    }

    public List<String> readUserInputOneLine(InputStream inputStream) {
        List<String> lines = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new java.io.InputStreamReader(inputStream, StandardCharsets.UTF_8));
        String line = readUserInputOneLine(reader);
        if (line != null) {
            lines.addAll(wordsFromLine(line));
        }

        return lines;
    }

    private String readUserInputOneLine(BufferedReader reader) {
        try {
            return reader.readLine();
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to read input stream", e);
        }
    }

    private List<String> wordsFromLine(String line) {
        return line.isBlank() ? List.of() : List.of(line.trim().split("\\s+"));
    }
}
