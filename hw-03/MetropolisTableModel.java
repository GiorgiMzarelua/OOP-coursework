import javax.swing.table.AbstractTableModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;



public class MetropolisTableModel extends AbstractTableModel {
    private List<Object[]> data = new ArrayList<>();
    private final String[] columnNames = {"METROPOLIS", "CONTINENT", "POPULATION"};
    private Connection conn;
    private String pwd = "Bozartma";
    private String user = "root";


    /**
     * Constructor
     * @throws SQLException
     */
    public MetropolisTableModel() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/gmzar23";
        conn = DriverManager.getConnection(url, user, pwd);
    }


    /**
     * adds a metropolis in the database
     * @param metropolis
     * @param continent
     * @param population
     * @throws SQLException
     */
    public void add(String metropolis, String continent, long population) throws SQLException {
        String sql = "INSERT INTO metropolises (metropolis, continent, population) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, metropolis);
            stmt.setString(2, continent);
            stmt.setLong(3, population);
            stmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        data.clear();
        data.add(new Object[]{metropolis, continent, population});
        fireTableDataChanged();
    }


    /**
     * searchs the metropolis in the database
     * @param metropolis
     * @param continent
     * @param population
     * @param populationLargerThan
     * @param exactMatch
     * @throws SQLException
     */
    public void search(String metropolis, String continent, String population,
                       boolean populationLargerThan, boolean exactMatch) throws SQLException {
        data.clear();
        StringBuilder sql = new StringBuilder("SELECT * FROM metropolises WHERE 1=1");
        if (metropolis.isEmpty() == false) sql.append(" AND metropolis ").append(exactMatch ? "= ?" : "LIKE ?");
        if (continent.isEmpty() == false) sql.append(" AND continent ").append(exactMatch ? "= ?" : "LIKE ?");
        if (!population.isEmpty()) sql.append(" AND population ").append(populationLargerThan ? "> ?" : "< ?");
        try (PreparedStatement stmt = conn.prepareStatement(sql.toString())) {
            int paramIndex = 1;
            if (metropolis.isEmpty() == false) stmt.setString(paramIndex++, exactMatch ? metropolis : "%" + metropolis + "%");
            if (continent.isEmpty() == false) stmt.setString(paramIndex++, exactMatch ? continent : "%" + continent + "%");
            if (population.isEmpty() == false) stmt.setLong(paramIndex, Long.parseLong(population));
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                data.add(new Object[]{
                        rs.getString("metropolis"), rs.getString("continent"), rs.getLong("population")
                });
            }
        }
        fireTableDataChanged();
    }

    /**
     * return columnCount
     * @return
     */
    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    /**
     * returns quantity of rows in the database
     * @return
     */

    @Override
    public int getRowCount() {
        return data.size();
    }

    /**
     * returns the name of the column
     * @param column  the column being queried
     * @return
     */
    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    /**
     * returns the value
     * @param rowIndex        the row whose value is to be queried
     * @param columnIndex     the column whose value is to be queried
     * @return
     */
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        return data.get(rowIndex)[columnIndex];
    }

}