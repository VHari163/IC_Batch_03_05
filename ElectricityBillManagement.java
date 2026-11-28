import java.sql.*;
import java.util.Scanner;
public class ElectricityBillManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/ElectricityDB";
        String username = "root";
        String password = "your_password";
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            int choice;
            do {
                System.out.println("\n1. Insert Electricity Bill");
                System.out.println("2. Display All Bills");
                System.out.println("3. Search Bill By ID");
                System.out.println("4. Display Unpaid Bills");
                System.out.println("5. Customers Consumed More Than 200 Units");
                System.out.println("6. Update Payment Status");
                System.out.println("7. Total Amount of Unpaid Bills");
                System.out.println("8. Exit");
                System.out.print("Enter Your Choice: ");
                choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        System.out.print("Enter Bill ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Customer Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Units Consumed: ");
                        int units = sc.nextInt();
                        System.out.print("Enter Amount: ");
                        double amount = sc.nextDouble();
                        sc.nextLine();
                        System.out.print("Enter Payment Status: ");
                        String status = sc.nextLine();
                        String insertQuery = "INSERT INTO electricity_bills VALUES (?, ?, ?, ?, ?)";
                        PreparedStatement ps1 = con.prepareStatement(insertQuery);
                        ps1.setInt(1, id);
                        ps1.setString(2, name);
                        ps1.setInt(3, units);
                        ps1.setDouble(4, amount);
                        ps1.setString(5, status);
                        int inserted = ps1.executeUpdate();
                        if (inserted > 0) {
                            System.out.println("Bill Inserted Successfully");
                        }
                        ps1.close();
                        break;
                    case 2:
                        String selectQuery = "SELECT * FROM electricity_bills";
                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery(selectQuery);
                        while (rs.next()) {
                            System.out.println(
                                rs.getInt("bill_id") + " " +
                                rs.getString("customer_name") + " " +
                                rs.getInt("units_consumed") + " " +
                                rs.getDouble("amount") + " " +
                                rs.getString("payment_status")
                            );
                        }
                        rs.close();
                        st.close();
                        break;
                    case 3:
                        System.out.print("Enter Bill ID: ");
                        int searchId = sc.nextInt();
                        String searchQuery = "SELECT * FROM electricity_bills WHERE bill_id = ?";
                        PreparedStatement ps2 = con.prepareStatement(searchQuery);
                        ps2.setInt(1, searchId);
                        ResultSet rs2 = ps2.executeQuery();
                        if (rs2.next()) {
                            System.out.println(
                                rs2.getInt("bill_id") + " " +
                                rs2.getString("customer_name") + " " +
                                rs2.getInt("units_consumed") + " " +
                                rs2.getDouble("amount") + " " +
                                rs2.getString("payment_status")
                            );
                        } else {
                            System.out.println("Bill Not Found");
                        }
                        rs2.close();
                        ps2.close();
                        break;
                    case 4:
                        String unpaidQuery = "SELECT * FROM electricity_bills WHERE payment_status = 'Unpaid'";
                        Statement st2 = con.createStatement();
                        ResultSet rs3 = st2.executeQuery(unpaidQuery);
                        while (rs3.next()) {
                            System.out.println(
                                rs3.getInt("bill_id") + " " +
                                rs3.getString("customer_name") + " " +
                                rs3.getInt("units_consumed") + " " +
                                rs3.getDouble("amount") + " " +
                                rs3.getString("payment_status")
                            );
                        }
                        rs3.close();
                        st2.close();
                        break;
                    case 5:
                        String unitsQuery = "SELECT * FROM electricity_bills WHERE units_consumed > 200";
                        Statement st3 = con.createStatement();
                        ResultSet rs4 = st3.executeQuery(unitsQuery);
                        while (rs4.next()) {
                            System.out.println(
                                rs4.getString("customer_name") + " - " +
                                rs4.getInt("units_consumed") + " Units"
                            );
                        }
                        rs4.close();
                        st3.close();
                        break;
                    case 6:
                        System.out.print("Enter Bill ID: ");
                        int updateId = sc.nextInt();
                        String updateQuery = "UPDATE electricity_bills SET payment_status = 'Paid' WHERE bill_id = ?";
                        PreparedStatement ps3 = con.prepareStatement(updateQuery);
                        ps3.setInt(1, updateId);
                        int updated = ps3.executeUpdate();
                        if (updated > 0) {
                            System.out.println("Payment Status Updated Successfully");
                        } else {
                            System.out.println("Bill Not Found");
                        }
                        ps3.close();
                        break;
                    case 7:
                        String totalQuery = "SELECT SUM(amount) AS total FROM electricity_bills WHERE payment_status = 'Unpaid'";
                        Statement st4 = con.createStatement();
                        ResultSet rs5 = st4.executeQuery(totalQuery);
                        if (rs5.next()) {
                            System.out.println("Total Unpaid Amount: " + rs5.getDouble("total"));
                        }
                        rs5.close();
                        st4.close();
                        break;
                    case 8:
                        System.out.println("Exiting Electricity Bill Management");
                        break;
                    default:
                        System.out.println("Invalid Choice");
                }
            } while (choice != 8);
            con.close();
            sc.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
