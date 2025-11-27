import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        try {
            new MetropolisView();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
