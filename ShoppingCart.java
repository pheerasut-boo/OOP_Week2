import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private List<CartItem> items;
    private static final double VAT_RATE = 0.07;

    public ShoppingCart() {
        this.items = new ArrayList<>();
    }

    // เพิ่มสินค้าลงตะกร้า (หากมีสินค้านี้อยู่แล้ว จะบวกจำนวนเพิ่ม)
    public void addItem(Product product, int quantity) {
        if (quantity <= 0) {
            System.out.println("❌ ข้อผิดพลาด: จำนวนสินค้าต้องมากกว่า 0");
            return;
        }

        for (CartItem item : items) {
            if (item.getProduct().getProductId().equalsIgnoreCase(product.getProductId())) {
                item.addQuantity(quantity);
                System.out.println("✅ เพิ่มจำนวน \"" + product.getName() + "\" เป็น " + item.getQuantity() + " ชิ้น");
                return;
            }
        }

        items.add(new CartItem(product, quantity));
        System.out.println("✅ เพิ่ม \"" + product.getName() + "\" จำนวน " + quantity + " ชิ้น ลงตะกร้าแล้ว");
    }

    // แก้ไขจำนวนสินค้าในตะกร้า (หากใส่ 0 จะลบรายการออก)
    public boolean updateQuantity(String productId, int newQuantity) {
        for (int i = 0; i < items.size(); i++) {
            CartItem item = items.get(i);
            if (item.getProduct().getProductId().equalsIgnoreCase(productId)) {
                if (newQuantity <= 0) {
                    items.remove(i);
                    System.out.println("🗑️ ลบสินค้า \"" + item.getProduct().getName() + "\" ออกจากตะกร้าแล้ว");
                } else {
                    item.setQuantity(newQuantity);
                    System.out.println("🔄 อัปเดตจำนวน \"" + item.getProduct().getName() + "\" เป็น " + newQuantity + " ชิ้น");
                }
                return true;
            }
        }
        return false;
    }

    // ลบสินค้าออกจากตะกร้าตามรหัสสินค้า
    public boolean removeItem(String productId) {
        return items.removeIf(item -> item.getProduct().getProductId().equalsIgnoreCase(productId));
    }

    // ล้างตะกร้าสินค้าทั้งหมด
    public void clearCart() {
        items.clear();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    // คำนวณยอดรวมก่อนภาษี
    public double calculateTotalBeforeTax() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    // คำนวณภาษีมูลค่าเพิ่ม 7%
    public double calculateTax() {
        return calculateTotalBeforeTax() * VAT_RATE;
    }

    // คำนวณยอดสุทธิรวมภาษี
    public double calculateGrandTotal() {
        return calculateTotalBeforeTax() + calculateTax();
    }

    // แสดงรายการในตะกร้าและสรุปยอดเงิน
    public void displayCart() {
        System.out.println("\n================================================================================");
        System.out.println("                              🛒 ตะกร้าสินค้าของคุณ (YOUR CART)");
        System.out.println("================================================================================");
        if (items.isEmpty()) {
            System.out.println("   (ไม่มีสินค้าในตะกร้า)");
        } else {
            for (CartItem item : items) {
                System.out.println("   " + item);
            }
            System.out.println("--------------------------------------------------------------------------------");
            System.out.printf("   ยอดรวมก่อนภาษี (Subtotal)   : %,12.2f บาท%n", calculateTotalBeforeTax());
            System.out.printf("   ภาษีมูลค่าเพิ่ม 7%% (VAT 7%%)  : %,12.2f บาท%n", calculateTax());
            System.out.printf("   ยอดชำระสุทธิ (Grand Total)  : %,12.2f บาท%n", calculateGrandTotal());
        }
        System.out.println("================================================================================\n");
    }
}