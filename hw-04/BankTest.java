import org.junit.*;
import static org.junit.Assert.*;
import java.io.*;
import java.lang.reflect.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class BankTest {
    private static final String TEST_FILE = "test_transactions.txt";
    private Bank bank;
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outContent;

    @Before
    public void setUp() {
        bank = new Bank();
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    @After
    public void tearDown() {
        new File(TEST_FILE).delete();
        System.setOut(originalOut);
    }

    private int getAccountBalance(int accountId) throws Exception {
        Field accountsField = Bank.class.getDeclaredField("accounts");
        accountsField.setAccessible(true);
        Object[] accounts = (Object[]) accountsField.get(bank);
        Field balanceField = accounts[accountId].getClass().getDeclaredField("balance");
        balanceField.setAccessible(true);
        return balanceField.getInt(accounts[accountId]);
    }

    private int getAccountTransactions(int accountId) throws Exception {
        Field accountsField = Bank.class.getDeclaredField("accounts");
        accountsField.setAccessible(true);
        Object[] accounts = (Object[]) accountsField.get(bank);
        Field transactionsField = accounts[accountId].getClass().getDeclaredField("transactions");
        transactionsField.setAccessible(true);
        return transactionsField.getInt(accounts[accountId]);
    }

    private void createTestFile(String content) throws IOException {
        PrintWriter writer = new PrintWriter(TEST_FILE);
        writer.println(content);
        writer.close();
    }

    @Test
    public void testSingleTransaction() throws Exception {
        createTestFile("1 2 100");
        bank.processFile(TEST_FILE, 1);

        assertEquals(900, getAccountBalance(1));
        assertEquals(1100, getAccountBalance(2));
        assertEquals(1, getAccountTransactions(1));
        assertEquals(1, getAccountTransactions(2));
    }


    @Test
    public void testMainMethodWithValidArgs() throws Exception {
        createTestFile("1 2 100");
        Bank.main(new String[]{TEST_FILE, "2"});
        String output = outContent.toString();
        assertTrue(output.contains("acct: 1 bal: 900"));
        assertTrue(output.contains("acct: 2 bal: 1100"));
    }


}



