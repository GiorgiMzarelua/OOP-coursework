package BasicStoreWebsite;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class SQLDAO {
    private Connection conn;
    public SQLDAO() throws SQLException {
        this.conn = connectSQL();
    }

    private Connection connectSQL() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/gmzar23";
        String user = "root";
        String password = "Bozartma";
        return DriverManager.getConnection(url, user, password);
    }

    public List<Product> getAllProducts() throws SQLException {
        List<Product> products = new ArrayList<Product>();
        ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM products");
        while(rs.next()) {
            products.add(new Product(rs.getString("productid"), rs.getString("name"), rs.getString("imagefile"), rs.getDouble("price")));
        }
        return products;
    }

    public Map<String, Product> getAllProductsById() throws SQLException {
        Map<String, Product> products = new HashMap<String, Product>();
        ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM products");
        while(rs.next()) {
            Product p = new Product(rs.getString("productid"), rs.getString("name"), rs.getString("imagefile"), rs.getDouble("price"));
            products.put(p.productId(), p);
        }
        return products;
    }

    public Product getProductById(String productId) throws SQLException {
        ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM products");
        while(rs.next()){
            if(rs.getString("productid").equals(productId)){
                Product ans = new Product(rs.getString("productid"), rs.getString("name"), rs.getString("imagefile"), rs.getDouble("price"));
                return ans;
            }
        }
        return null;
    }


    public void closeConnection() throws SQLException {
        if(conn != null && !conn.isClosed()){
            conn.close();
        }
    }
}
