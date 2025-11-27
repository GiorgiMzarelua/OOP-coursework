import org.junit.Test;
import static org.junit.Assert.*;
import java.security.NoSuchAlgorithmException;

public class CrackerTest {

    @Test
    public void test1() throws NoSuchAlgorithmException {
        String input = "";
        String expected = "da39a3ee5e6b4b0d3255bfef95601890afd80709";
        assertEquals(expected, Cracker.generateHash(input));
    }

    @Test
    public void tes2() throws NoSuchAlgorithmException {
        String testString = "test";
        Cracker.main(new String[]{testString});
    }

    @Test
    public void test3() throws NoSuchAlgorithmException {
        String knownHash = "7c211433f02071597741e6ff5a8ea34789abbf43";
        Cracker.main(new String[]{knownHash, "5", "0"});
        Cracker.main(new String[]{knownHash, "5", "41"});
    }

    @Test
    public void test4() throws NoSuchAlgorithmException {
        String knownHash = "7c211433f02071597741e6ff5a8ea34789abbf43";
        Cracker.main(new String[]{knownHash, "5", "4"});
    }

    @Test
    public void test5() throws NoSuchAlgorithmException {
        String knownHash = "7c211433f02071597741e6ff5a8ea34789abbf43";
        Cracker.main(new String[]{knownHash, "5"});
    }


}