
import words.Configuration;
import words.TaskRunner;
import words.WordCountRunner;


public class JavaApplication {


    public static void main(String[] args) {
        TaskRunner runner = new WordCountRunner();
        runner.run();
    }

}
