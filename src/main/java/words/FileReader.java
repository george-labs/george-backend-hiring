package words;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileReader extends words.InputStreamReader implements ReadInput {
    private final Path path;

    public FileReader(Path path) {
        this.path = path;
    }

    @Override
    public List<String> readUserInput() {
        if (Files.notExists(path)) {
            throw new IllegalArgumentException("File does not exist: " + path);
        }
        try (InputStream inputStream = Files.newInputStream(path)) {
            return readUserInput(inputStream);
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to read file: " + path, e);
        }
    }

}
