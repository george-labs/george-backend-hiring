
import words.TaskRunner;
import words.WordCountRunner;


public class JavaApplication {


    public static void main(String[] args) {

        TaskRunner runner = new WordCountRunner();
        if (args.length == 1) {
            runner = new WordCountRunner(args[0]);
        }
        runner.run();
    }

}
