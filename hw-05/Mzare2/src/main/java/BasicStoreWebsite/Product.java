package BasicStoreWebsite;

public class Product {
    private String productId;
    private String name;
    private String imagefile;
    private double price;

    public Product(String productId, String productName, String image, double price) {
        this.productId = productId;
        this.name = productName;
        this.imagefile = image;
        this.price = price;
    }

    public String productId() {
        return productId;
    }
    public String name() {
        return name;
    }
    public String imagefile() {
        return imagefile;
    }
    public double price() {
        return price;
    }


}
