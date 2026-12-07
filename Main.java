import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<Product> catalog = new ArrayList<>();
    private static ShoppingCart cart = new ShoppingCart();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initCatalog();
        boolean running = true;

        System.out.println("🛍️ ยินดีต้อนรับสู่ระบบร้านค้าออนไลน์ (Online Shopping Cart CLI)");

        while (running) {
            printMenu();
            System.out.print("👉 เลือกเมนู (1-6): ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    displayCatalog();
                    break;
                case "2":
                    handleAddToCart();
                    break;
                case "3":
                    cart.displayCart();
                    break;
                case "4":
                    handleUpdateQuantity();
                    break;
                case "5":
                    handleRemoveItem();
                    break;
                case "6":
                    handleCheckout();
                    break;
                case "0":
                    running = false;
                    System.out.println("👋 ขอบคุณที่ใช้บริการครับ!");
                    break;
                default:
                    System.out.println("⚠️ กรุณาเลือกหมายเลขเมนูให้ถูกต้อง (0-6)");
            }
        }
        scanner.close();
    }

    // สร้างรายการสินค้าเริ่มต้นในร้าน
    private static void initCatalog() {
        catalog.add(new Product("P001", "Mechanical Keyboard", 2590.00));
        catalog.add(new Product("P002", "Wireless Gaming Mouse", 1490.00));
        catalog.add(new Product("P003", "USB-C Multiport Hub", 890.00));
        catalog.add(new Product("P004", "27-inch IPS Monitor", 6900.00));
        catalog.add(new Product("P005", "Laptop Stand Aluminum", 550.00));
    }

    private static void printMenu() {
        System.out.println("\n---------------- เมนูหลัก (MAIN MENU) ----------------");
        System.out.println("1. แสดงรายการสินค้าทั้งหมด (View Product Catalog)");
        System.out.println("2. เพิ่มสินค้าลงตะกร้า (Add Item to Cart)");
        System.out.println("3. ดูตะกร้าสินค้า (View Shopping Cart)");
        System.out.println("4. แก้ไขจำนวนสินค้าในตะกร้า (Update Item Quantity)");
        System.out.println("5. ลบสินค้าออกจากตะกร้า (Remove Item from Cart)");
        System.out.println("6. ชำระเงิน (Checkout)");
        System.out.println("0. ออกจากโปรแกรม (Exit)");
        System.out.println("-----------------------------------------------------");
    }

    private static void displayCatalog() {
        System.out.println("\n--- รายการสินค้าในร้าน (PRODUCT CATALOG) ---");
        for (Product p : catalog) {
            System.out.println("  " + p);
        }
    }

    private static Product findProductInCatalog(String id) {
        for (Product p : catalog) {
            if (p.getProductId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    private static void handleAddToCart() {
        displayCatalog();
        System.out.print("\nกรอกรหัสสินค้าที่ต้องการเพิ่ม (เช่น P001): ");
        String id = scanner.nextLine().trim();
        Product product = findProductInCatalog(id);

        if (product == null) {
            System.out.println("❌ ไม่พบรหัสสินค้า: " + id);
            return;
        }

        System.out.print("กรอกจำนวนที่ต้องการ: ");
        try {
            int qty = Integer.parseInt(scanner.nextLine().trim());
            cart.addItem(product, qty);
        } catch (NumberFormatException e) {
            System.out.println("❌ กรุณากรอกจำนวนเป็นตัวเลขจำนวนเต็ม");
        }
    }

    private static void handleUpdateQuantity() {
        if (cart.isEmpty()) {
            System.out.println("⚠️ ตะกร้าสินค้าว่างเปล่า");
            return;
        }
        cart.displayCart();
        System.out.print("กรอกรหัสสินค้าที่ต้องการแก้ไขจำนวน: ");
        String id = scanner.nextLine().trim();

        System.out.print("กรอกจำนวนใหม่ (ใส่ 0 เพื่อลบออก): ");
        try {
            int newQty = Integer.parseInt(scanner.nextLine().trim());
            if (!cart.updateQuantity(id, newQty)) {
                System.out.println("❌ ไม่พบรหัสสินค้า " + id + " ในตะกร้า");
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ กรุณากรอกจำนวนเป็นตัวเลขจำนวนเต็ม");
        }
    }

    private static void handleRemoveItem() {
        if (cart.isEmpty()) {
            System.out.println("⚠️ ตะกร้าสินค้าว่างเปล่า");
            return;
        }
        cart.displayCart();
        System.out.print("กรอกรหัสสินค้าที่ต้องการลบ: ");
        String id = scanner.nextLine().trim();

        if (cart.removeItem(id)) {
            System.out.println("🗑️ ลบสินค้ารหัส " + id + " ออกจากตะกร้าเรียบร้อยแล้ว");
        } else {
            System.out.println("❌ ไม่พบรหัสสินค้า " + id + " ในตะกร้า");
        }
    }

    private static void handleCheckout() {
        if (cart.isEmpty()) {
            System.out.println("⚠️ ไม่สามารถชำระเงินได้ เนื่องจากไม่มีสินค้าในตะกร้า");
            return;
        }
        cart.displayCart();
        System.out.print("ยืนยันการสั่งซื้อและชำระเงินหรือไม่? (Y/N): ");
        String confirm = scanner.nextLine().trim();

        if (confirm.equalsIgnoreCase("Y")) {
            System.out.printf("🎉 ชำระเงินสำเร็จ ยอดสุทธิ %.2f บาท ขอบคุณที่สั่งซื้อสินค้ากับเรา!%n", cart.calculateGrandTotal());
            cart.clearCart();
        } else {
            System.out.println("⏸️ ยกเลิกการชำระเงิน สินค้ายังคงอยู่ในตะกร้า");
        }
    }
}