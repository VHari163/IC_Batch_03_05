
import java.sql.*;
import java.util.Scanner;

public class CustomerDetails {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/CustomerDB";
        String username = "root";
        String password = "your_password";

        try {

            Connection con = DriverManager.getConnection(url, username, password);

            System.out.print("Enter Customer ID: ");
            int id = sc.nextInt();

            String searchQuery = "SELECT * FROM customers WHERE customer_id = ?";

            PreparedStatement ps1 = con.prepareStatement(searchQuery);

            ps1.setInt(1, id);

            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {

                System.out.println("\nExisting Customer Details:");

                System.out.println("Customer ID: " + rs.getInt("customer_id"));
                System.out.println("Customer Name: " + rs.getString("customer_name"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Phone: " + rs.getString("phone"));

                sc.nextLine();

                System.out.print("\nEnter New Email: ");
                String newEmail = sc.nextLine();

                System.out.print("Enter New Phone Number: ");
                String newPhone = sc.nextLine();

                String updateQuery = "UPDATE customers SET email = ?, phone = ? WHERE customer_id = ?";

                PreparedStatement ps2 = con.prepareStatement(updateQuery);

                ps2.setString(1, newEmail);
                ps2.setString(2, newPhone);
                ps2.setInt(3, id);

                int updated = ps2.executeUpdate();

                if (updated > 0) {

                    System.out.println("\nCustomer Details Updated Successfully");

                    String displayQuery = "SELECT * FROM customers WHERE customer_id = ?";

                    PreparedStatement ps3 = con.prepareStatement(displayQuery);

                    ps3.setInt(1, id);

                    ResultSet rs2 = ps3.executeQuery();

                    if (rs2.next()) {

                        System.out.println("\nUpdated Customer Details:");

                        System.out.println("Customer ID: " + rs2.getInt("customer_id"));
                        System.out.println("Customer Name: " + rs2.getString("customer_name"));
                        System.out.println("Email: " + rs2.getString("email"));
                        System.out.println("Phone: " + rs2.getString("phone"));
                    }

                    rs2.close();
                    ps3.close();

                } else {
                    System.out.println("No Changes Made");
                }

                ps2.close();

            } else {

                System.out.println("Customer Record Not Found");
            }

            rs.close();
            ps1.close();
            con.close();
            sc.close();

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }
    }
}
