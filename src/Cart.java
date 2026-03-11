import java.sql.*;

public class Cart {

    Connection conn = DBConnection.getConnection();

    // Add product to cart table in MySQL
    public void addToCart(Product p) {
        String sql = "INSERT INTO cart (product_id, name, price) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, p.getId());
            ps.setString(2, p.getName());
            ps.setDouble(3, p.getPrice());
            ps.executeUpdate();
            System.out.println("'" + p.getName() + "' added to cart!");
        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not add to cart: " + e.getMessage());
        }
    }

    // Show all items currently in cart
    public void showCart() {
        String sql = "SELECT * FROM cart";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n----- Your Cart -----");
            double total = 0;
            boolean isEmpty = true;

            while (rs.next()) {
                isEmpty = false;
                int    id    = rs.getInt("product_id");
                String name  = rs.getString("name");
                double price = rs.getDouble("price");
                String time  = rs.getString("added_at");
                System.out.printf("ID: %-4d | Name: %-20s | Price: Rs. %-8.2f | Added: %s%n",
                        id, name, price, time);
                total += price;
            }

            if (isEmpty) {
                System.out.println("Your cart is empty.");
            } else {
                System.out.printf("Total Amount: Rs. %.2f%n", total);
            }

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not fetch cart: " + e.getMessage());
        }
    }

    // Checkout — move cart items to orders table & clear the cart
    public void checkout() {
        // Checking if cart is empty first
        String checkSql = "SELECT COUNT(*) FROM cart";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(checkSql)) {
            rs.next();
            if (rs.getInt(1) == 0) {
                System.out.println("Cart is empty. Nothing to checkout.");
                return;
            }
        } catch (SQLException e) {
            System.out.println("[DB ERROR] " + e.getMessage());
            return;
        }

        // it Move items from cart → orders
        String moveSql = "INSERT INTO orders (product_id, name, price) " +
                         "SELECT product_id, name, price FROM cart";

        // Calculate total for display
        String totalSql = "SELECT SUM(price) AS total FROM cart";

        try (Statement stmt = conn.createStatement()) {

            // Show order summary
            ResultSet rs = stmt.executeQuery("SELECT * FROM cart");
            System.out.println("\n===== ORDER SUMMARY =====");
            while (rs.next()) {
                System.out.printf("ID: %-4d | Name: %-20s | Price: Rs. %.2f%n",
                        rs.getInt("product_id"),
                        rs.getString("name"),
                        rs.getDouble("price"));
            }

            // Get total
            ResultSet totalRs = stmt.executeQuery(totalSql);
            totalRs.next();
            double total = totalRs.getDouble("total");

            // Move to orders
            conn.prepareStatement(moveSql).executeUpdate();

            // Clear cart
            stmt.executeUpdate("DELETE FROM cart");

            System.out.printf("%nCheckout Successful! Total Amount Paid: Rs. %.2f%n", total);
            System.out.println("Thank you for shopping with ShopEase!");
            System.out.println("Your order has been saved to Order History.");

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Checkout failed: " + e.getMessage());
        }
    }
}