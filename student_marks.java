
import java.sql.*;
import java.util.*;

public class student_marks {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/HariTest";
        String username = "root";
        String password = "Hari@9515";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Connection Successful!");

            while (true) {

                System.out.println("\n1. Insert student examination marks");
                System.out.println("2. Display all student marks");
                System.out.println("3. Search marks using student ID");
                System.out.println("4. Display students who scored more than 80");
                System.out.println("5. Display students who failed");
                System.out.println("6. Update marks for a particular student");
                System.out.println("7. Display the highest marks");
                System.out.println("8. Exit");

                System.out.println("Enter your choice:");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:

                        String insert = "INSERT INTO student_marks (mark_id, student_id, subject, marks, result) VALUES (?, ?, ?, ?, ?)";

                        PreparedStatement pre = con.prepareStatement(insert);

                        System.out.println("Enter marks ID:");
                        int id = sc.nextInt();

                        System.out.println("Enter student ID:");
                        int studentId = sc.nextInt();
                        sc.nextLine();

                        System.out.println("Enter subject:");
                        String subject = sc.nextLine();

                        System.out.println("Enter marks:");
                        int marks = sc.nextInt();
                        sc.nextLine();

                        String result = marks >= 35 ? "PASS" : "FAIL";

                        pre.setInt(1, id);
                        pre.setInt(2, studentId);
                        pre.setString(3, subject);
                        pre.setInt(4, marks);
                        pre.setString(5, result);

                        int count = pre.executeUpdate();

                        if (count > 0) {
                            System.out.println("Student Marks Inserted Successfully!");
                        }

                        break;

                    case 2:

                        String query1 = "SELECT * FROM student_marks";

                        Statement st1 = con.createStatement();

                        ResultSet rs1 = st1.executeQuery(query1);

                        boolean found1 = false;

                        while (rs1.next()) {

                            found1 = true;

                            System.out.println("\nMarks ID: " + rs1.getInt("mark_id"));
                            System.out.println("Student ID: " + rs1.getInt("student_id"));
                            System.out.println("Subject: " + rs1.getString("subject"));
                            System.out.println("Marks: " + rs1.getInt("marks"));
                            System.out.println("Result: " + rs1.getString("result"));

                            System.out.println("--------------------------------");
                        }

                        if (!found1) {
                            System.out.println("No Student Records Found!");
                        }

                        break;

                    case 3:

                        System.out.println("Enter student ID:");
                        int searchId = sc.nextInt();

                        String query2 = "SELECT * FROM student_marks WHERE student_id = ?";

                        PreparedStatement pre1 = con.prepareStatement(query2);

                        pre1.setInt(1, searchId);

                        ResultSet rs2 = pre1.executeQuery();

                        if (rs2.next()) {

                            do {
                                System.out.println("\nMarks ID: " + rs2.getInt("mark_id"));
                                System.out.println("Student ID: " + rs2.getInt("student_id"));
                                System.out.println("Subject: " + rs2.getString("subject"));
                                System.out.println("Marks: " + rs2.getInt("marks"));
                                System.out.println("Result: " + rs2.getString("result"));

                            } while (rs2.next());

                        } else {
                            System.out.println("Student Not Found!");
                        }

                        break;

                    case 4:

                        String query3 = "SELECT * FROM student_marks WHERE marks > ?";

                        PreparedStatement pre2 = con.prepareStatement(query3);

                        pre2.setInt(1, 80);

                        ResultSet rs3 = pre2.executeQuery();

                        boolean found2 = false;

                        while (rs3.next()) {

                            found2 = true;

                            System.out.println("\nStudent ID: " + rs3.getInt("student_id"));
                            System.out.println("Subject: " + rs3.getString("subject"));
                            System.out.println("Marks: " + rs3.getInt("marks"));
                            System.out.println("Result: " + rs3.getString("result"));

                            System.out.println("--------------------------------");
                        }

                        if (!found2) {
                            System.out.println("No Students Scored More Than 80!");
                        }

                        break;

                    case 5:

                        String query4 = "SELECT * FROM student_marks WHERE marks < ?";

                        PreparedStatement pre3 = con.prepareStatement(query4);

                        pre3.setInt(1, 35);

                        ResultSet rs4 = pre3.executeQuery();

                        boolean found3 = false;

                        while (rs4.next()) {

                            found3 = true;

                            System.out.println("\nStudent ID: " + rs4.getInt("student_id"));
                            System.out.println("Subject: " + rs4.getString("subject"));
                            System.out.println("Marks: " + rs4.getInt("marks"));
                            System.out.println("Result: " + rs4.getString("result"));

                            System.out.println("--------------------------------");
                        }

                        if (!found3) {
                            System.out.println("No Failed Students Found!");
                        }

                        break;

                    case 6:

                        System.out.println("Enter marks ID to update:");
                        int updateId = sc.nextInt();

                        System.out.println("Enter new marks:");
                        int newMarks = sc.nextInt();

                        String newResult = newMarks >= 35 ? "PASS" : "FAIL";

                        String update = "UPDATE student_marks SET marks = ?, result = ? WHERE mark_id = ?";

                        PreparedStatement pre4 = con.prepareStatement(update);

                        pre4.setInt(1, newMarks);
                        pre4.setString(2, newResult);
                        pre4.setInt(3, updateId);

                        int updated = pre4.executeUpdate();

                        if (updated > 0) {
                            System.out.println("Marks Updated Successfully!");
                        } else {
                            System.out.println("Marks ID Not Found!");
                        }

                        break;

                    case 7:

                        String query5 = "SELECT * FROM student_marks WHERE marks = (SELECT MAX(marks) FROM student_marks)";

                        Statement st2 = con.createStatement();

                        ResultSet rs5 = st2.executeQuery(query5);

                        if (rs5.next()) {

                            do {
                                System.out.println("\nHighest Marks: " + rs5.getInt("marks"));
                                System.out.println("Student ID: " + rs5.getInt("student_id"));
                                System.out.println("Subject: " + rs5.getString("subject"));
                                System.out.println("Result: " + rs5.getString("result"));

                            } while (rs5.next());

                        } else {
                            System.out.println("No Student Records Found!");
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
