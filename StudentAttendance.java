
import java.sql.*;
import java.util.Scanner;

public class StudentAttendance {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/AttendanceDB";
        String username = "root";
        String password = "your_password";

        try {

            Connection con = DriverManager.getConnection(url, username, password);

            int choice;

            do {

                System.out.println("\n1. Insert Attendance");
                System.out.println("2. Display All Attendance Records");
                System.out.println("3. Search Attendance By Student ID");
                System.out.println("4. Calculate Attendance Percentage");
                System.out.println("5. Update Attendance");
                System.out.println("6. Students Below 75%");
                System.out.println("7. Students Above 90%");
                System.out.println("8. Exit");

                System.out.print("Enter Your Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        System.out.print("Enter Attendance ID: ");
                        int aid = sc.nextInt();

                        System.out.print("Enter Student ID: ");
                        int sid = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Total Classes: ");
                        int total = sc.nextInt();

                        System.out.print("Enter Attended Classes: ");
                        int attended = sc.nextInt();

                        if (total <= 0 || attended < 0 || attended > total) {
                            System.out.println("Invalid Attendance Details");
                            break;
                        }

                        double percentage = (attended * 100.0) / total;

                        String insertQuery = "INSERT INTO attendance VALUES (?, ?, ?, ?, ?, ?)";

                        PreparedStatement ps1 = con.prepareStatement(insertQuery);

                        ps1.setInt(1, aid);
                        ps1.setInt(2, sid);
                        ps1.setString(3, name);
                        ps1.setInt(4, total);
                        ps1.setInt(5, attended);
                        ps1.setDouble(6, percentage);

                        int inserted = ps1.executeUpdate();

                        if (inserted > 0) {
                            System.out.println("Attendance Inserted Successfully");
                        }

                        ps1.close();

                        break;

                    case 2:

                        String selectQuery = "SELECT * FROM attendance";

                        Statement st1 = con.createStatement();

                        ResultSet rs1 = st1.executeQuery(selectQuery);

                        while (rs1.next()) {

                            System.out.println(
                                rs1.getInt("attendance_id") + " " +
                                rs1.getInt("student_id") + " " +
                                rs1.getString("student_name") + " " +
                                rs1.getInt("total_classes") + " " +
                                rs1.getInt("attended_classes") + " " +
                                rs1.getDouble("attendance_percentage") + "%"
                            );
                        }

                        rs1.close();
                        st1.close();

                        break;

                    case 3:

                        System.out.print("Enter Student ID: ");
                        int searchId = sc.nextInt();

                        String searchQuery = "SELECT * FROM attendance WHERE student_id = ?";

                        PreparedStatement ps2 = con.prepareStatement(searchQuery);

                        ps2.setInt(1, searchId);

                        ResultSet rs2 = ps2.executeQuery();

                        if (rs2.next()) {

                            System.out.println(
                                rs2.getInt("attendance_id") + " " +
                                rs2.getInt("student_id") + " " +
                                rs2.getString("student_name") + " " +
                                rs2.getInt("total_classes") + " " +
                                rs2.getInt("attended_classes") + " " +
                                rs2.getDouble("attendance_percentage") + "%"
                            );

                        } else {
                            System.out.println("Student Attendance Record Not Found");
                        }

                        rs2.close();
                        ps2.close();

                        break;

                    case 4:

                        System.out.print("Enter Student ID: ");
                        int calculateId = sc.nextInt();

                        String calculateQuery = "SELECT student_name, total_classes, attended_classes FROM attendance WHERE student_id = ?";

                        PreparedStatement ps3 = con.prepareStatement(calculateQuery);

                        ps3.setInt(1, calculateId);

                        ResultSet rs3 = ps3.executeQuery();

                        if (rs3.next()) {

                            int totalClasses = rs3.getInt("total_classes");
                            int attendedClasses = rs3.getInt("attended_classes");

                            double result = (attendedClasses * 100.0) / totalClasses;

                            System.out.println("Student Name: " + rs3.getString("student_name"));
                            System.out.println("Attendance Percentage: " + result + "%");

                        } else {
                            System.out.println("Student Not Found");
                        }

                        rs3.close();
                        ps3.close();

                        break;

                    case 5:

                        System.out.print("Enter Student ID: ");
                        int updateId = sc.nextInt();

                        String updateQuery = "UPDATE attendance SET total_classes = total_classes + 1, attended_classes = attended_classes + 1 WHERE student_id = ?";

                        PreparedStatement ps4 = con.prepareStatement(updateQuery);

                        ps4.setInt(1, updateId);

                        int updated = ps4.executeUpdate();

                        if (updated > 0) {

                            String percentageQuery = "UPDATE attendance SET attendance_percentage = (attended_classes * 100.0) / total_classes WHERE student_id = ?";

                            PreparedStatement ps5 = con.prepareStatement(percentageQuery);

                            ps5.setInt(1, updateId);
                            ps5.executeUpdate();

                            ps5.close();

                            System.out.println("Attendance Updated Successfully");

                        } else {
                            System.out.println("Student Not Found");
                        }

                        ps4.close();

                        break;

                    case 6:

                        String belowQuery = "SELECT * FROM attendance WHERE attendance_percentage < 75";

                        Statement st2 = con.createStatement();

                        ResultSet rs4 = st2.executeQuery(belowQuery);

                        while (rs4.next()) {

                            System.out.println(
                                rs4.getInt("student_id") + " " +
                                rs4.getString("student_name") + " " +
                                rs4.getDouble("attendance_percentage") + "%"
                            );
                        }

                        rs4.close();
                        st2.close();

                        break;

                    case 7:

                        String aboveQuery = "SELECT * FROM attendance WHERE attendance_percentage > 90";

                        Statement st3 = con.createStatement();

                        ResultSet rs5 = st3.executeQuery(aboveQuery);

                        while (rs5.next()) {

                            System.out.println(
                                rs5.getInt("student_id") + " " +
                                rs5.getString("student_name") + " " +
                                rs5.getDouble("attendance_percentage") + "%"
                            );
                        }

                        rs5.close();
                        st3.close();

                        break;

                    case 8:

                        System.out.println("Exiting Student Attendance Management");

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
