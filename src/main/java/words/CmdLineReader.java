package words;

import java.util.List;

public class CmdLineReader extends words.InputStreamReader implements ReadInput {
    @Override
    public List<String> readUserInput() {
        return readUserInputOneLine(System.in);
    }
}
