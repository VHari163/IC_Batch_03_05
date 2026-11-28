
import java.sql.*;
import java.util.Scanner;

public class CustomerPurchaseReport {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/ShoppingReportDB";
        String username = "root";
        String password = "Hari@9515";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            int choice;

            do {
                System.out.println("\n1. Customer Purchase Details");
                System.out.println("2. Product Order Details");
                System.out.println("3. Display All Customers");
                System.out.println("4. Total Orders Per Customer");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                if (choice == 1) {
                    String query = "SELECT c.customer_name, p.product_name " +
                                   "FROM customers c " +
                                   "JOIN orders o ON c.customer_id = o.customer_id " +
                                   "JOIN products p ON o.product_id = p.product_id";

                    PreparedStatement ps = con.prepareStatement(query);
                    ResultSet rs = ps.executeQuery();

                    System.out.println("\nCustomer Name\tProduct Name");

                    while (rs.next()) {
                        System.out.println(
                            rs.getString("customer_name") + "\t\t" +
                            rs.getString("product_name")
                        );
                    }

                    rs.close();
                    ps.close();

                } else if (choice == 2) {
                    String query = "SELECT p.product_name, o.quantity, o.total_amount " +
                                   "FROM orders o " +
                                   "JOIN products p ON o.product_id = p.product_id";

                    PreparedStatement ps = con.prepareStatement(query);
                    ResultSet rs = ps.executeQuery();

                    System.out.println("\nProduct Name\tQuantity\tTotal Amount");

                    while (rs.next()) {
                        System.out.println(
                            rs.getString("product_name") + "\t\t" +
                            rs.getInt("quantity") + "\t\t" +
                            rs.getDouble("total_amount")
                        );
                    }

                    rs.close();
                    ps.close();

                } else if (choice == 3) {
                    String query = "SELECT c.customer_id, c.customer_name, p.product_name " +
                                   "FROM customers c " +
                                   "LEFT JOIN orders o ON c.customer_id = o.customer_id " +
                                   "LEFT JOIN products p ON o.product_id = p.product_id " +
                                   "ORDER BY c.customer_id";

                    PreparedStatement ps = con.prepareStatement(query);
                    ResultSet rs = ps.executeQuery();

                    System.out.println("\nCustomer ID\tCustomer Name\tProduct Name");

                    while (rs.next()) {
                        String product = rs.getString("product_name");

                        if (product == null) {
                            product = "No Orders";
                        }

                        System.out.println(
                            rs.getInt("customer_id") + "\t\t" +
                            rs.getString("customer_name") + "\t\t" +
                            product
                        );
                    }

                    rs.close();
                    ps.close();

                } else if (choice == 4) {
                    String query = "SELECT c.customer_name, COUNT(o.order_id) AS total_orders " +
                                   "FROM customers c " +
                                   "LEFT JOIN orders o ON c.customer_id = o.customer_id " +
                                   "GROUP BY c.customer_id, c.customer_name " +
                                   "ORDER BY c.customer_id";

                    PreparedStatement ps = con.prepareStatement(query);
                    ResultSet rs = ps.executeQuery();

                    System.out.println("\nCustomer Name\tTotal Orders");

                    while (rs.next()) {
                        System.out.println(
                            rs.getString("customer_name") + "\t\t" +
                            rs.getInt("total_orders")
                        );
                    }

                    rs.close();
                    ps.close();

                } else if (choice == 5) {
                    System.out.println("Program closed.");

                } else {
                    System.out.println("Invalid choice.");
                }

            } while (choice != 5);

            con.close();
            sc.close();

        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}
