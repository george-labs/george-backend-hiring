import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class JavaApplicationTest {

    @Test
    public void testMain() {
        int expected = 5;

        int actual = 4 + 1;

        Assertions.assertEquals(expected, actual);

    }
}
