import org.junit.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import static org.junit.Assert.assertEquals;


public class MetropolisTest {

    private void deleteMetropolis(String city) {
        String url = "jdbc:mysql://localhost:3306/gmzar23";
        String user = "root";
        String pwd = "Bozartma";
        String sql = "DELETE FROM metropolises WHERE metropolis = ?";

        try (Connection conn = DriverManager.getConnection(url, user, pwd);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, city);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete metropolis: " + e.getMessage(), e);
        }
    }

    @Test
    public void test1() throws SQLException {
         MetropolisTableModel metropolis = new MetropolisTableModel();
         metropolis.add("Senaki", "Europe", 20000L);
         assertEquals(1, metropolis.getRowCount());
         assertEquals("Senaki", metropolis.getValueAt(0, 0));
         assertEquals("Europe", metropolis.getValueAt(0, 1));
         assertEquals(20000L, metropolis.getValueAt(0, 2));
         assertEquals(3, metropolis.getColumnCount());
         assertEquals("METROPOLIS", metropolis.getColumnName(0));
         deleteMetropolis("Senaki");
    }

    @Test
    public void test2() throws SQLException {
        MetropolisTableModel metropolis = new MetropolisTableModel();
        metropolis.add("Senaki", "Europe", 20000L);
        metropolis.search("S", "", "", true, false);
        assertEquals(metropolis.getValueAt(2, 0), "Senaki");
        assertEquals(metropolis.getValueAt(2, 1),   "Europe");
        deleteMetropolis("Senaki");
    }

    @Test
    public void test3() throws SQLException {
        MetropolisTableModel metropolis = new MetropolisTableModel();
        metropolis.search("San Jose", "North America", "1000", true, true);
        assertEquals(metropolis.getValueAt(0, 0), "San Jose");
        assertEquals(metropolis.getValueAt(0, 1),   "North America");
    }


}

