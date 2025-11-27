package BasicStoreWebsite;

import org.junit.Test;

import java.sql.SQLException;
import java.util.Map;

import static org.junit.Assert.assertEquals;

public class CartTest {
    @Test
    public void test1() throws SQLException {
        double totalPrice = 19.95;
        double delta = 0.01;
        Cart cart = new Cart();
        Product p = new Product("TS","Seal Tee","SealTShirt.jpg",19.95);
        Map<String, Cart.ItemInfo> mp = cart.getItems();
        assertEquals(0, mp.size());
        assertEquals(0, cart.ConcreteQuantity("TS"));
        cart.updateItem(p.productId(), cart.ConcreteQuantity(p.productId()) + 1);
        int ans = cart.ConcreteQuantity("TS");
        assertEquals(1, ans);
        cart.removeItem(p.productId());
        assertEquals(0, cart.ConcreteQuantity("TS"));
        Cart.ItemInfo newItm = new Cart.ItemInfo(1, 19.95, "Seal Tee", "TS");
        assertEquals("Seal Tee", newItm.getName());
        assertEquals(19.95, newItm.getPrice(), delta);
        cart.updateItem(p.productId(), cart.ConcreteQuantity(p.productId()) + 1);
        cart.updateItem(p.productId(), cart.ConcreteQuantity(p.productId()) + 1);
        assertEquals(2, cart.ConcreteQuantity("TS"));
    }
}
