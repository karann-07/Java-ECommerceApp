import java.util.Scanner;

public class UserPanel {

    Scanner sc = new Scanner(System.in);
    ProductService service;
    Cart cart;
    OrderService orderService;                      

    public UserPanel(ProductService service, Cart cart) {
        this.service      = service;
        this.cart         = cart;
        this.orderService = new OrderService();     
    }

    public void open() {
        System.out.println("\nWelcome to 'ShopEase' - Your Friendly E-Commerce Platform!");
        while (true) {
            System.out.println("\n===== SHOPPING MENU =====");
            System.out.println("1. View Products");
            System.out.println("2. Add Product to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Checkout");
            System.out.println("5. View Order History");       
            System.out.println("6. View Shopping Summary");    
            System.out.println("7. Exit Shopping");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    service.showProducts();
                    break;
                case 2:
                    System.out.print("Enter Product ID to Add to Cart: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    Product p = service.findProduct(id);
                    if (p != null) cart.addToCart(p);
                    else           System.out.println("Product Not Found!");
                    break;
                case 3:
                    cart.showCart();
                    break;
                case 4:
                    cart.checkout();
                    break;
                case 5:
                    orderService.showOrderHistory();            
                    break;
                case 6:
                    orderService.showOrderSummary();            
                    break;
                case 7:
                    System.out.println("Thank you for visiting ShopEase! Come again.");
                    return;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}