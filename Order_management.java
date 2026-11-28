
import java.sql.*;
import java.util.*;

public class Order_management {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/HariTest";
        String username = "root";
        String password = "Hari@9515";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Connection Successful!");

            while (true) {

                System.out.println("\n1. Insert new customer order");
                System.out.println("2. Display all orders");
                System.out.println("3. Search order using ID");
                System.out.println("4. Display orders by customer");
                System.out.println("5. Update order status");
                System.out.println("6. Display pending orders");
                System.out.println("7. Delete cancelled order");
                System.out.println("8. Exit");

                System.out.println("Enter your choice:");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:

                        String insert = "INSERT INTO orders (order_id, customer_name, product_name, quantity, total_amount, order_status) VALUES (?, ?, ?, ?, ?, ?)";

                        PreparedStatement pre = con.prepareStatement(insert);

                        System.out.println("Enter order ID:");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.println("Enter customer name:");
                        String customer = sc.nextLine();

                        System.out.println("Enter product name:");
                        String product = sc.nextLine();

                        System.out.println("Enter quantity:");
                        int quantity = sc.nextInt();

                        System.out.println("Enter total amount:");
                        double amount = sc.nextDouble();
                        sc.nextLine();

                        System.out.println("Enter order status:");
                        String status = sc.nextLine();

                        if (quantity <= 0 || amount < 0) {
                            System.out.println("Enter valid quantity and amount!");
                            break;
                        }

                        pre.setInt(1, id);
                        pre.setString(2, customer);
                        pre.setString(3, product);
                        pre.setInt(4, quantity);
                        pre.setDouble(5, amount);
                        pre.setString(6, status);

                        int inserted = pre.executeUpdate();

                        if (inserted > 0) {
                            System.out.println("Order Inserted Successfully!");
                        }

                        break;

                    case 2:

                        String query1 = "SELECT * FROM orders";

                        Statement st1 = con.createStatement();

                        ResultSet rs1 = st1.executeQuery(query1);

                        boolean found1 = false;

                        while (rs1.next()) {

                            found1 = true;

                            System.out.println("\nOrder ID: " + rs1.getInt("order_id"));
                            System.out.println("Customer Name: " + rs1.getString("customer_name"));
                            System.out.println("Product Name: " + rs1.getString("product_name"));
                            System.out.println("Quantity: " + rs1.getInt("quantity"));
                            System.out.println("Total Amount: " + rs1.getDouble("total_amount"));
                            System.out.println("Order Status: " + rs1.getString("order_status"));

                            System.out.println("--------------------------------");
                        }

                        if (!found1) {
                            System.out.println("No Orders Found!");
                        }

                        break;

                    case 3:

                        System.out.println("Enter order ID:");
                        int searchId = sc.nextInt();

                        String query2 = "SELECT * FROM orders WHERE order_id = ?";

                        PreparedStatement pre1 = con.prepareStatement(query2);

                        pre1.setInt(1, searchId);

                        ResultSet rs2 = pre1.executeQuery();

                        if (rs2.next()) {

                            System.out.println("\nOrder ID: " + rs2.getInt("order_id"));
                            System.out.println("Customer Name: " + rs2.getString("customer_name"));
                            System.out.println("Product Name: " + rs2.getString("product_name"));
                            System.out.println("Quantity: " + rs2.getInt("quantity"));
                            System.out.println("Total Amount: " + rs2.getDouble("total_amount"));
                            System.out.println("Order Status: " + rs2.getString("order_status"));

                        } else {
                            System.out.println("Order Not Found!");
                        }

                        break;

                    case 4:

                        System.out.println("Enter customer name:");
                        String searchCustomer = sc.nextLine();

                        String query3 = "SELECT * FROM orders WHERE customer_name = ?";

                        PreparedStatement pre2 = con.prepareStatement(query3);

                        pre2.setString(1, searchCustomer);

                        ResultSet rs3 = pre2.executeQuery();

                        boolean found2 = false;

                        while (rs3.next()) {

                            found2 = true;

                            System.out.println("\nOrder ID: " + rs3.getInt("order_id"));
                            System.out.println("Customer Name: " + rs3.getString("customer_name"));
                            System.out.println("Product Name: " + rs3.getString("product_name"));
                            System.out.println("Quantity: " + rs3.getInt("quantity"));
                            System.out.println("Total Amount: " + rs3.getDouble("total_amount"));
                            System.out.println("Order Status: " + rs3.getString("order_status"));

                            System.out.println("--------------------------------");
                        }

                        if (!found2) {
                            System.out.println("No Orders Found for This Customer!");
                        }

                        break;

                    case 5:

                        System.out.println("Enter order ID:");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.println("Enter new order status:");
                        String newStatus = sc.nextLine();

                        String update = "UPDATE orders SET order_status = ? WHERE order_id = ?";

                        PreparedStatement pre3 = con.prepareStatement(update);

                        pre3.setString(1, newStatus);
                        pre3.setInt(2, updateId);

                        int updated = pre3.executeUpdate();

                        if (updated > 0) {
                            System.out.println("Order Status Updated Successfully!");
                        } else {
                            System.out.println("Order ID Not Found!");
                        }

                        break;

                    case 6:

                        String query4 = "SELECT * FROM orders WHERE order_status = ?";

                        PreparedStatement pre4 = con.prepareStatement(query4);

                        pre4.setString(1, "Pending");

                        ResultSet rs4 = pre4.executeQuery();

                        boolean found3 = false;

                        while (rs4.next()) {

                            found3 = true;

                            System.out.println("\nOrder ID: " + rs4.getInt("order_id"));
                            System.out.println("Customer Name: " + rs4.getString("customer_name"));
                            System.out.println("Product Name: " + rs4.getString("product_name"));
                            System.out.println("Quantity: " + rs4.getInt("quantity"));
                            System.out.println("Total Amount: " + rs4.getDouble("total_amount"));
                            System.out.println("Order Status: " + rs4.getString("order_status"));

                            System.out.println("--------------------------------");
                        }

                        if (!found3) {
                            System.out.println("No Pending Orders Found!");
                        }

                        break;

                    case 7:

                        System.out.println("Enter cancelled order ID:");
                        int deleteId = sc.nextInt();

                        String delete = "DELETE FROM orders WHERE order_id = ? AND order_status = ?";

                        PreparedStatement pre5 = con.prepareStatement(delete);

                        pre5.setInt(1, deleteId);
                        pre5.setString(2, "Cancelled");

                        int deleted = pre5.executeUpdate();

                        if (deleted > 0) {
                            System.out.println("Cancelled Order Deleted Successfully!");
                        } else {
                            System.out.println("Cancelled Order Not Found!");
                        }

                        break;

                    case 8:

                        System.out.println("Exiting Program...");
                        con.close();
                        sc.close();
                        return;

                    default:

                        System.out.println("Invalid Choice!");

                }
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}
