package UserLoginSystem;
import org.junit.Test;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class AccountManagerTest {

    @Test
    public void test1(){
        AccountManager accountManager = new AccountManager();
        assertTrue(accountManager.validLogin("Molly", "FloPup"));
        assertTrue(accountManager.validLogin("Patrick", "1234"));
        assertFalse(accountManager.validLogin("Molly", "123"));
        assertFalse(accountManager.createAccount("Molly", "123"));
        assertTrue(accountManager.createAccount("Giorgi", "123"));
    }
}
