package BasicStoreWebsite;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class Cart {
    private Map<String, ItemInfo> items;

    public Cart() {
        items = new HashMap<String, ItemInfo>();
    }


    public void updateItem(String productId, int quantity) throws SQLException {
        SQLDAO sqldao = new SQLDAO();
        Product p = sqldao.getProductById(productId);
        if (!items.containsKey(productId)) {
            ItemInfo tmp = new ItemInfo(quantity, p.price(), p.name(), productId);
            items.put(productId, tmp);
        } else {
            ItemInfo tmp = items.get(productId);
            tmp.quantity = quantity;
            items.put(productId, tmp);
        }
    }

    public void removeItem(String productId) {
        items.remove(productId);
    }

    public Map<String, ItemInfo> getItems() {
        return items;
    }

    public int ConcreteQuantity(String productId) {
        if (items.containsKey(productId)) return items.get(productId).getQuantity();
        return 0;
    }

    public static class ItemInfo {
        public Integer quantity;
        public Double price;
        public String name;
        public String id;

        ItemInfo(Integer quantity, Double price, String name, String id) {
            this.quantity = quantity;
            this.price = price;
            this.name = name;
            this.id = id;
        }

        public Integer getQuantity() {
            return quantity;
        }

        public Double getPrice() {
            return price;
        }

        public String getName() {
            return name;
        }
    }
}
