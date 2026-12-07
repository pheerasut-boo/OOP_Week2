public class CartItem {
    private Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("สินค้าต้องไม่เป็นค่าว่าง (Product cannot be null)");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("จำนวนสินค้าต้องมากกว่า 0 (Quantity must be greater than 0)");
        }
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void addQuantity(int amount) {
        if (amount > 0) {
            this.quantity += amount;
        }
    }

    public void setQuantity(int quantity) {
        if (quantity > 0) {
            this.quantity = quantity;
        } else {
            throw new IllegalArgumentException("จำนวนสินค้าต้องมากกว่า 0");
        }
    }

    public double getSubtotal() {
        return product.getPrice() * quantity;
    }

    @Override
    public String toString() {
        return String.format("%-8s | %-22s | ราคา: %8.2f | จำนวน: %3d | รวม: %10.2f บาท",
                product.getProductId(),
                product.getName(),
                product.getPrice(),
                quantity,
                getSubtotal());
    }
}