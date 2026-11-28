
import java.sql.*;
import java.util.*;

public class employee {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/HariTest";
        String username = "root";
        String password = "Hari@9515";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Connection Successful!");

            String query = "SELECT * FROM employee";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            System.out.println("\n========== EMPLOYEE DETAILS ==========");

            while (rs.next()) {

                System.out.println("Employee ID: " + rs.getInt("employee_id"));
                System.out.println("Employee Name: " + rs.getString("employee_name"));
                System.out.println("Designation: " + rs.getString("designation"));
                System.out.println("Salary: " + rs.getDouble("salary"));
                System.out.println("Department: " + rs.getString("department"));

                System.out.println("--------------------------------");
            }

            System.out.println("Enter Employee ID:");
            int id = sc.nextInt();

            System.out.println("Enter New Salary:");
            double salary = sc.nextDouble();

            String update = "UPDATE employee SET salary = ? WHERE employee_id = ?";

            PreparedStatement pre = con.prepareStatement(update);

            pre.setDouble(1, salary);
            pre.setInt(2, id);

            int result = pre.executeUpdate();

            if (result > 0) {

                System.out.println("Salary Updated Successfully!");

                String query1 = "SELECT * FROM employee WHERE employee_id = ?";

                PreparedStatement pre1 = con.prepareStatement(query1);

                pre1.setInt(1, id);

                ResultSet rs1 = pre1.executeQuery();

                if (rs1.next()) {

                    System.out.println("\n========== UPDATED EMPLOYEE DETAILS ==========");

                    System.out.println("Employee ID: " + rs1.getInt("employee_id"));
                    System.out.println("Employee Name: " + rs1.getString("employee_name"));
                    System.out.println("Designation: " + rs1.getString("designation"));
                    System.out.println("Salary: " + rs1.getDouble("salary"));
                    System.out.println("Department: " + rs1.getString("department"));
                }

            } else {

                System.out.println("Employee ID Not Found!");
            }

            con.close();
            sc.close();

        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}
