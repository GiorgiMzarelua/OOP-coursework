package BasicStoreWebsite;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public class DAOTest {
    private SQLDAO sqlDao;

    @Before
    public void setUp() throws SQLException {
        sqlDao = new SQLDAO();
    }

    @After
    public void tearDown() throws SQLException {
        if (sqlDao != null) sqlDao.closeConnection();
    }

    @Test
    public void testGetAllProducts() throws SQLException {
        List<Product> products = sqlDao.getAllProducts();
        assertNotNull("Product list should not be null", products);
        assertFalse("Product list should not be empty", products.isEmpty());
        assertEquals("Should return all 14 products", 14, products.size());
        boolean foundHoodie = false;
        for (Product p : products) {
            if (p.productId().equals("HC") && p.name().equals("Classic Hoodie")) {
                foundHoodie = true;
                assertEquals("Hoodie price should match", 40.00, p.price(), 0.001);
                break;
            }
        }
        assertTrue("Should find Classic Hoodie", foundHoodie);
    }

    @Test
    public void testGetAllProductsByName() throws SQLException {
        Map<String, Product> products = sqlDao.getAllProductsById();
        assertNotNull("Product map should not be null", products);
        assertFalse("Product map should not be empty", products.isEmpty());
        assertEquals("Should return all 14 products", 14, products.size());
        Product hoodie = products.get("HC");
        assertNotNull("Should find Classic Hoodie by ID", hoodie);
        assertEquals("Hoodie name should match", "Classic Hoodie", hoodie.name());
        assertEquals("Hoodie price should match", 40.00, hoodie.price(), 0.001);
    }

    @Test
    public void testGetProductById() throws SQLException {
        Product hoodie = sqlDao.getProductById("HC");
        assertNotNull("Should find Classic Hoodie", hoodie);
        assertEquals("Product ID should match", "HC", hoodie.productId());
        assertEquals("Name should match", "Classic Hoodie", hoodie.name());
        assertEquals("Price should match", 40.00, hoodie.price(), 0.001);
        Product missing = sqlDao.getProductById("XXX");
        assertNull("Should return null for unknown product", missing);
    }

    @Test(expected = SQLException.class)
    public void testConnectionClosed() throws SQLException {
        sqlDao.closeConnection();
        sqlDao.getAllProducts();
    }
}