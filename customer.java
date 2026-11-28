
import java.sql.*;
import java.util.*;

public class customer {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/HariTest";
        String username = "root";
        String password = "Hari@9515";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Connection Successful!");

            while (true) {

                System.out.println("\n1. Register a new customer");
                System.out.println("2. Display all customers");
                System.out.println("3. Search using customer ID");
                System.out.println("4. Search using phone number");
                System.out.println("5. Display customers by city");
                System.out.println("6. Exit");

                System.out.println("Enter your choice:");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:

                        String insert = "INSERT INTO customers (customer_id, customer_name, email, phone, city) VALUES (?, ?, ?, ?, ?)";

                        PreparedStatement pre = con.prepareStatement(insert);

                        System.out.println("Enter customer ID:");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.println("Enter customer name:");
                        String name = sc.nextLine();

                        System.out.println("Enter email:");
                        String email = sc.nextLine();

                        System.out.println("Enter phone:");
                        String phone = sc.nextLine();

                        System.out.println("Enter city:");
                        String city = sc.nextLine();

                        pre.setInt(1, id);
                        pre.setString(2, name);
                        pre.setString(3, email);
                        pre.setString(4, phone);
                        pre.setString(5, city);

                        int result = pre.executeUpdate();

                        if (result > 0) {
                            System.out.println("Customer Registered Successfully!");
                        }

                        break;

                    case 2:

                        String query1 = "SELECT * FROM customers";

                        Statement st1 = con.createStatement();

                        ResultSet rs1 = st1.executeQuery(query1);

                        boolean found1 = false;

                        while (rs1.next()) {

                            found1 = true;

                            System.out.println("\nCustomer ID: " + rs1.getInt("customer_id"));
                            System.out.println("Customer Name: " + rs1.getString("customer_name"));
                            System.out.println("Email: " + rs1.getString("email"));
                            System.out.println("Phone: " + rs1.getString("phone"));
                            System.out.println("City: " + rs1.getString("city"));

                            System.out.println("--------------------------------");
                        }

                        if (!found1) {
                            System.out.println("No Customers Found!");
                        }

                        break;

                    case 3:

                        System.out.println("Enter customer ID:");
                        int searchId = sc.nextInt();

                        String query2 = "SELECT * FROM customers WHERE customer_id = ?";

                        PreparedStatement pre1 = con.prepareStatement(query2);

                        pre1.setInt(1, searchId);

                        ResultSet rs2 = pre1.executeQuery();

                        if (rs2.next()) {

                            System.out.println("Customer ID: " + rs2.getInt("customer_id"));
                            System.out.println("Customer Name: " + rs2.getString("customer_name"));
                            System.out.println("Email: " + rs2.getString("email"));
                            System.out.println("Phone: " + rs2.getString("phone"));
                            System.out.println("City: " + rs2.getString("city"));

                        } else {
                            System.out.println("Customer Not Found!");
                        }

                        break;

                    case 4:

                        System.out.println("Enter phone number:");
                        String searchPhone = sc.nextLine();

                        String query3 = "SELECT * FROM customers WHERE phone = ?";

                        PreparedStatement pre2 = con.prepareStatement(query3);

                        pre2.setString(1, searchPhone);

                        ResultSet rs3 = pre2.executeQuery();

                        if (rs3.next()) {

                            do {
                                System.out.println("Customer ID: " + rs3.getInt("customer_id"));
                                System.out.println("Customer Name: " + rs3.getString("customer_name"));
                                System.out.println("Email: " + rs3.getString("email"));
                                System.out.println("Phone: " + rs3.getString("phone"));
                                System.out.println("City: " + rs3.getString("city"));

                            } while (rs3.next());

                        } else {
                            System.out.println("Customer Not Found!");
                        }

                        break;

                    case 5:

                        System.out.println("Enter city:");
                        String searchCity = sc.nextLine();

                        String query4 = "SELECT * FROM customers WHERE city = ?";

                        PreparedStatement pre3 = con.prepareStatement(query4);

                        pre3.setString(1, searchCity);

                        ResultSet rs4 = pre3.executeQuery();

                        if (rs4.next()) {

                            do {
                                System.out.println("Customer ID: " + rs4.getInt("customer_id"));
                                System.out.println("Customer Name: " + rs4.getString("customer_name"));
                                System.out.println("Email: " + rs4.getString("email"));
                                System.out.println("Phone: " + rs4.getString("phone"));
                                System.out.println("City: " + rs4.getString("city"));

                            } while (rs4.next());

                        } else {
                            System.out.println("No Customers Found in This City!");
                        }

                        break;

                    case 6:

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
