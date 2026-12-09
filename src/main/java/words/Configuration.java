package words;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class Configuration {

    private final static String STOPWORDS_FILE = "stopwords.txt";

    private final List<String> stopwords = new ArrayList<>();

    private static Configuration config;

    private Configuration() {
    }

    public synchronized static Configuration getInstance() {
        if (config == null) {
            config = new Configuration();
            config.loadStopwords();
        }
        return config;
    }

    private void loadStopwords() {
        InputStream resource = Configuration.class.getClassLoader().getResourceAsStream(STOPWORDS_FILE);
        if (resource == null) {
            throw new RuntimeException(STOPWORDS_FILE + " not found");
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(resource, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (isTheWord(line)) {
                    stopwords.add(line);
                } else {
                    throw new RuntimeException("Stopwords file format is invalid." +
                            " Each stopword should be on a separate line without whitespace.");
                }
            }
        } catch (IOException e) {
            System.out.println("Failed to read resource: " + STOPWORDS_FILE);
        }

    }

    private static boolean isTheWord(String line) {
        return line.chars().noneMatch(Character::isWhitespace)
                && !line.isBlank()
                && line.matches("[a-zA-Z]+");
    }

    public List<String> getStopwords() {
        return stopwords;
    }

}
