import java.sql.*;

public class OrderService {

    Connection conn = DBConnection.getConnection();

    // Show complete order history from orders table
    public void showOrderHistory() {
        String sql = "SELECT * FROM orders ORDER BY ordered_at DESC";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n========== ORDER HISTORY ==========");
            double grandTotal = 0;
            boolean isEmpty = true;
            int currentOrder = -1;
            String currentTime = "";

            while (rs.next()) {
                isEmpty = false;
                int    orderId   = rs.getInt("order_id");
                int    productId = rs.getInt("product_id");
                String name      = rs.getString("name");
                double price     = rs.getDouble("price");
                String time      = rs.getString("ordered_at");

                System.out.printf("Order #%-4d | Product ID: %-4d | Name: %-20s | Price: Rs. %-8.2f | Date: %s%n",
                        orderId, productId, name, price, time);

                grandTotal += price;
            }

            if (isEmpty) {
                System.out.println("No orders placed yet.");
            } else {
                System.out.println("===================================");
                System.out.printf("Grand Total Spent: Rs. %.2f%n", grandTotal);
                System.out.println("===================================");
            }

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not fetch order history: " + e.getMessage());
        }
    }

    // Show how many orders placed & total spent
    public void showOrderSummary() {
        String sql = "SELECT COUNT(*) AS total_orders, SUM(price) AS total_spent FROM orders";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                int totalOrders = rs.getInt("total_orders");
                double totalSpent = rs.getDouble("total_spent");
                System.out.println("\n----- Your Shopping Summary -----");
                System.out.println("Total Items Ordered : " + totalOrders);
                System.out.printf("Total Amount Spent  : Rs. %.2f%n", totalSpent);
                System.out.println("---------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not fetch summary: " + e.getMessage());
        }
    }
}