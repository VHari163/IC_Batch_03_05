
import java.sql.*;
import java.util.Scanner;

public class SalesRevenueReport {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/SalesDB";
        String username = "root";
        String password = "your_password";

        try {

            Connection con = DriverManager.getConnection(url, username, password);

            int choice;

            do {

                System.out.println("\n1. Display All Sales");
                System.out.println("2. Calculate Total Revenue");
                System.out.println("3. Calculate Average Sales");
                System.out.println("4. Find Highest Sales");
                System.out.println("5. Find Lowest Sales");
                System.out.println("6. Count Total Transactions");
                System.out.println("7. Display Sales By Date");
                System.out.println("8. Exit");

                System.out.print("Enter Your Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        String query1 = "SELECT * FROM sales";

                        Statement st1 = con.createStatement();

                        ResultSet rs1 = st1.executeQuery(query1);

                        while (rs1.next()) {

                            System.out.println(
                                rs1.getInt("sale_id") + " " +
                                rs1.getString("product_name") + " " +
                                rs1.getInt("quantity") + " " +
                                rs1.getDouble("amount") + " " +
                                rs1.getDate("sale_date")
                            );
                        }

                        rs1.close();
                        st1.close();

                        break;

                    case 2:

                        String query2 = "SELECT SUM(amount) AS total_revenue FROM sales";

                        Statement st2 = con.createStatement();

                        ResultSet rs2 = st2.executeQuery(query2);

                        if (rs2.next()) {
                            System.out.println("Total Revenue: " + rs2.getDouble("total_revenue"));
                        }

                        rs2.close();
                        st2.close();

                        break;

                    case 3:

                        String query3 = "SELECT AVG(amount) AS average_sales FROM sales";

                        Statement st3 = con.createStatement();

                        ResultSet rs3 = st3.executeQuery(query3);

                        if (rs3.next()) {
                            System.out.println("Average Sales Amount: " + rs3.getDouble("average_sales"));
                        }

                        rs3.close();
                        st3.close();

                        break;

                    case 4:

                        String query4 = "SELECT MAX(amount) AS highest_sales FROM sales";

                        Statement st4 = con.createStatement();

                        ResultSet rs4 = st4.executeQuery(query4);

                        if (rs4.next()) {
                            System.out.println("Highest Sales Amount: " + rs4.getDouble("highest_sales"));
                        }

                        rs4.close();
                        st4.close();

                        break;

                    case 5:

                        String query5 = "SELECT MIN(amount) AS lowest_sales FROM sales";

                        Statement st5 = con.createStatement();

                        ResultSet rs5 = st5.executeQuery(query5);

                        if (rs5.next()) {
                            System.out.println("Lowest Sales Amount: " + rs5.getDouble("lowest_sales"));
                        }

                        rs5.close();
                        st5.close();

                        break;

                    case 6:

                        String query6 = "SELECT COUNT(*) AS total_transactions FROM sales";

                        Statement st6 = con.createStatement();

                        ResultSet rs6 = st6.executeQuery(query6);

                        if (rs6.next()) {
                            System.out.println("Total Transactions: " + rs6.getInt("total_transactions"));
                        }

                        rs6.close();
                        st6.close();

                        break;

                    case 7:

                        sc.nextLine();

                        System.out.print("Enter Sale Date (YYYY-MM-DD): ");
                        String date = sc.nextLine();

                        String query7 = "SELECT * FROM sales WHERE sale_date = ?";

                        PreparedStatement ps = con.prepareStatement(query7);

                        ps.setDate(1, Date.valueOf(date));

                        ResultSet rs7 = ps.executeQuery();

                        boolean found = false;

                        while (rs7.next()) {

                            found = true;

                            System.out.println(
                                rs7.getInt("sale_id") + " " +
                                rs7.getString("product_name") + " " +
                                rs7.getInt("quantity") + " " +
                                rs7.getDouble("amount") + " " +
                                rs7.getDate("sale_date")
                            );
                        }

                        if (!found) {
                            System.out.println("No Sales Found On This Date");
                        }

                        rs7.close();
                        ps.close();

                        break;

                    case 8:

                        System.out.println("Exiting Sales Revenue Report");

                        break;

                    default:

                        System.out.println("Invalid Choice");
                }

            } while (choice != 8);

            con.close();
            sc.close();

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        } catch (IllegalArgumentException e) {

            System.out.println("Invalid Date Format. Use YYYY-MM-DD");

        }
    }
}
