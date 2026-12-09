package words;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FileReaderTest {

    @Test
    public void testReadFileValid() throws URISyntaxException {
        String fileName = "validinput.txt";
        URL resource = getClass().getClassLoader().getResource(fileName);
        assertNotNull(resource, "Test resource not found: " + fileName);

        ReadInput fileReader = new FileReader(Path.of(resource.toURI()));
        List<String> words = fileReader.readUserInput();
        assertEquals(List.of("aaa", "bbb", "ccc"), words);
    }

    @Test
    public void testReadFileValidSpaces() throws URISyntaxException {
        String fileName = "validinputspaces.txt";
        URL resource = getClass().getClassLoader().getResource(fileName);
        assertNotNull(resource, "Test resource not found: " + fileName);

        ReadInput fileReader = new FileReader(Path.of(resource.toURI()));
        List<String> words = fileReader.readUserInput();
        assertEquals(List.of("aaa", "bbb", "ccc"), words);
    }

    @Test
    public void testReadFileInvalidInput() throws URISyntaxException {
        ReadInput fileReader = new FileReader(Path.of("invalidinput.txt"));
        assertThrows(IllegalArgumentException.class, fileReader::readUserInput);
    }

    @Test
    public void testReadInputStream() {
        String input = "aaa bbb\nccc\n";
        FileReader fileReader = new FileReader(Path.of("unused.txt"));

        List<String> words = fileReader.readUserInput(
                new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));

        assertEquals(List.of("aaa", "bbb", "ccc"), words);
    }
}
