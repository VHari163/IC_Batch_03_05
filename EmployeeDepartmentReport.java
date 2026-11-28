
import java.sql.*;
import java.util.Scanner;

public class EmployeeDepartmentReport {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/CompanyDB";
        String username = "root";
        String password = "your_password";

        try {

            Connection con = DriverManager.getConnection(url, username, password);

            int choice;

            do {

                System.out.println("\n1. Display Employees by Department");
                System.out.println("2. Count Employees in Each Department");
                System.out.println("3. Calculate Average Salary");
                System.out.println("4. Employees Above Department Average Salary");
                System.out.println("5. Exit");

                System.out.print("Enter Your Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        sc.nextLine();

                        System.out.print("Enter Department: ");
                        String department = sc.nextLine();

                        String query1 = "SELECT * FROM employees WHERE department = ?";

                        PreparedStatement ps1 = con.prepareStatement(query1);
                        ps1.setString(1, department);

                        ResultSet rs1 = ps1.executeQuery();

                        boolean found = false;

                        while (rs1.next()) {

                            found = true;

                            System.out.println(
                                rs1.getInt("employee_id") + " " +
                                rs1.getString("employee_name") + " " +
                                rs1.getString("department") + " " +
                                rs1.getDouble("salary")
                            );
                        }

                        if (!found) {
                            System.out.println("No Employees Found");
                        }

                        rs1.close();
                        ps1.close();

                        break;

                    case 2:

                        String query2 = "SELECT department, COUNT(*) AS total FROM employees GROUP BY department";

                        Statement st1 = con.createStatement();

                        ResultSet rs2 = st1.executeQuery(query2);

                        while (rs2.next()) {

                            System.out.println(
                                rs2.getString("department") + " - " +
                                rs2.getInt("total") + " Employees"
                            );
                        }

                        rs2.close();
                        st1.close();

                        break;

                    case 3:

                        String query3 = "SELECT AVG(salary) AS average_salary FROM employees";

                        Statement st2 = con.createStatement();

                        ResultSet rs3 = st2.executeQuery(query3);

                        if (rs3.next()) {
                            System.out.println(
                                "Average Salary: " +
                                rs3.getDouble("average_salary")
                            );
                        }

                        rs3.close();
                        st2.close();

                        break;

                    case 4:

                        String query4 = "SELECT e.employee_id, e.employee_name, e.department, e.salary " +
                                        "FROM employees e " +
                                        "WHERE e.salary > (" +
                                        "SELECT AVG(e2.salary) FROM employees e2 " +
                                        "WHERE e2.department = e.department)";

                        Statement st3 = con.createStatement();

                        ResultSet rs4 = st3.executeQuery(query4);

                        while (rs4.next()) {

                            System.out.println(
                                rs4.getInt("employee_id") + " " +
                                rs4.getString("employee_name") + " " +
                                rs4.getString("department") + " " +
                                rs4.getDouble("salary")
                            );
                        }

                        rs4.close();
                        st3.close();

                        break;

                    case 5:

                        System.out.println("Exiting Employee Department Report");

                        break;

                    default:

                        System.out.println("Invalid Choice");
                }

            } while (choice != 5);

            con.close();
            sc.close();

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }
    }
}
