import java.util.Scanner;

public class AdminPanel {

    Scanner sc = new Scanner(System.in);
    ProductService service;

    public AdminPanel(ProductService service) {
        this.service = service;
    }

    public void open() {
        while (true) {
            System.out.println("\n===== ADMIN PANEL =====");
            System.out.println("1. Add Product");
            System.out.println("2. Update Product");
            System.out.println("3. Delete Product");
            System.out.println("4. View All Products");
            System.out.println("5. Logout");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1: service.addProduct();    break;
                case 2: service.updateProduct(); break;
                case 3: service.deleteProduct(); break;
                case 4: service.showProducts();  break;
                case 5:
                    System.out.println("Logged out from Admin Panel.");
                    return;
                default: System.out.println("Invalid Choice!");
            }
        }
    }
}
