import java.util.Scanner;

public class ECommerceApp {

    static Scanner sc      = new Scanner(System.in);
    static ProductService service = new ProductService();
    static Cart cart       = new Cart();

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("      Welcome to 'ShopEase' E-Commerce  ");
        System.out.println("========================================\n");

        final String ADMIN_USER = "Karann-07";
        final String ADMIN_PASS = "Karann-07";

        while (true) {
            System.out.println("\n===== LOGIN / SHOPPING OPTIONS =====");
            System.out.println("1. Admin Login");
            System.out.println("2. Shop as Guest");
            System.out.println("3. Exit Program");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Admin Username: ");
                    String user = sc.next();
                    System.out.print("Enter Admin Password: ");
                    String pass = sc.next();
                    sc.nextLine();
                    if (user.equals(ADMIN_USER) && pass.equals(ADMIN_PASS)) {
                        System.out.println("\nLogin Successful as ADMIN");
                        AdminPanel admin = new AdminPanel(service);
                        admin.open();
                    } else {
                        System.out.println("Invalid Admin Credentials!");
                    }
                    break;
                case 2:
                    UserPanel userPanel = new UserPanel(service, cart);
                    userPanel.open();
                    break;
                case 3:
                    System.out.println("Thank you for using ShopEase! Goodbye.");
                    DBConnection.closeConnection();
                    return;
                default:
                    System.out.println("Invalid Choice! Try Again.");
            }
        }
    }
}
