package BasicStoreWebsite;

import org.junit.Test;


import static org.junit.Assert.assertEquals;

public class ProductTest {
    @Test
    public void test1(){
        Product p = new Product("HLE", "Limited Edition Hood","LimitedEdHood.jpg",54.95);
        double delta = 0.001;
        assertEquals("HLE", p.productId());
        assertEquals("Limited Edition Hood", p.name());
        assertEquals(54.95, p.price(), delta);
        assertEquals("LimitedEdHood.jpg", p.imagefile());
    }
}
