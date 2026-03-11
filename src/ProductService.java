import java.sql.*;
import java.util.Scanner;

public class ProductService {

    Scanner sc = new Scanner(System.in);
    Connection conn = DBConnection.getConnection();

    // Shows all products from DB
    public void showProducts() {
        String sql = "SELECT * FROM products";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n----- Product List -----");
            boolean hasProducts = false;
            while (rs.next()) {
                hasProducts = true;
                Product p = new Product(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("price")
                );
                System.out.println(p);
            }
            if (!hasProducts) System.out.println("No Products Available.");

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not fetch products: " + e.getMessage());
        }
    }

    // Adding a new product to DB
    public void addProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Product Price: ");
        double price = sc.nextDouble();
        sc.nextLine();

        String sql = "INSERT INTO products (id, name, price) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setDouble(3, price);
            ps.executeUpdate();
            System.out.println("Product Added Successfully!");
        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not add product: " + e.getMessage());
        }
    }

    // Update existing product in DB
    public void updateProduct() {
        System.out.print("Enter Product ID to Update: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter New Name: ");
        String name = sc.nextLine();
        System.out.print("Enter New Price: ");
        double price = sc.nextDouble();
        sc.nextLine();

        String sql = "UPDATE products SET name = ?, price = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setDouble(2, price);
            ps.setInt(3, id);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("Product Updated Successfully!");
            else          System.out.println("Product Not Found!");
        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not update product: " + e.getMessage());
        }
    }

    // Delete a product from DB
    public void deleteProduct() {
        System.out.print("Enter Product ID to Delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        String sql = "DELETE FROM products WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("Product Deleted Successfully!");
            else          System.out.println("Product Not Found!");
        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not delete product: " + e.getMessage());
        }
    }

    // Finding a single product by ID from DB
    public Product findProduct(int id) {
        String sql = "SELECT * FROM products WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Product(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("price")
                );
            }
        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not find product: " + e.getMessage());
        }
        return null;
    }
}
