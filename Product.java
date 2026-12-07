public class Product {
    private String productId;
    private String name;
    private double price;

    public Product(String productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        setPrice(price);
    }

    public String getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            throw new IllegalArgumentException("ราคาสินค้าต้องไม่ติดลบ (Price cannot be negative)");
        }
    }

    @Override
    public String toString() {
        return String.format("[%s] %-25s ราคา: %,.2f บาท", productId, name, price);
    }
}