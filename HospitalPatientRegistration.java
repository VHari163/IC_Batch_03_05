
import java.sql.*;
import java.util.*;

public class HospitalPatientRegistration {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/HariTest";
        String username = "root";
        String password = "Hari@9515";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            while (true) {
                System.out.println("\n1. Register Patient");
                System.out.println("2. Display All Patients");
                System.out.println("3. Search Patient by ID");
                System.out.println("4. Search Patient by Disease");
                System.out.println("5. Update Assigned Doctor");
                System.out.println("6. Delete Patient");
                System.out.println("7. Display Patients by Doctor");
                System.out.println("8. Exit");

                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1: {
                        String sql = "INSERT INTO patients VALUES (?, ?, ?, ?, ?)";
                        PreparedStatement ps = con.prepareStatement(sql);

                        System.out.print("Enter Patient ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Patient Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Disease: ");
                        String disease = sc.nextLine();

                        System.out.print("Enter Doctor Name: ");
                        String doctor = sc.nextLine();

                        ps.setInt(1, id);
                        ps.setString(2, name);
                        ps.setInt(3, age);
                        ps.setString(4, disease);
                        ps.setString(5, doctor);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Patient Registered Successfully");
                        }

                        ps.close();
                        break;
                    }

                    case 2: {
                        String sql = "SELECT * FROM patients";
                        PreparedStatement ps = con.prepareStatement(sql);
                        ResultSet rs = ps.executeQuery();

                        while (rs.next()) {
                            System.out.println(
                                rs.getInt("patient_id") + " | " +
                                rs.getString("patient_name") + " | " +
                                rs.getInt("age") + " | " +
                                rs.getString("disease") + " | " +
                                rs.getString("doctor_name")
                            );
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    case 3: {
                        String sql = "SELECT * FROM patients WHERE patient_id = ?";
                        PreparedStatement ps = con.prepareStatement(sql);

                        System.out.print("Enter Patient ID: ");
                        int id = sc.nextInt();

                        ps.setInt(1, id);

                        ResultSet rs = ps.executeQuery();

                        if (rs.next()) {
                            System.out.println("Patient ID: " + rs.getInt("patient_id"));
                            System.out.println("Patient Name: " + rs.getString("patient_name"));
                            System.out.println("Age: " + rs.getInt("age"));
                            System.out.println("Disease: " + rs.getString("disease"));
                            System.out.println("Doctor: " + rs.getString("doctor_name"));
                        } else {
                            System.out.println("Patient Not Found");
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    case 4: {
                        String sql = "SELECT * FROM patients WHERE disease = ?";
                        PreparedStatement ps = con.prepareStatement(sql);

                        System.out.print("Enter Disease Name: ");
                        String disease = sc.nextLine();

                        ps.setString(1, disease);

                        ResultSet rs = ps.executeQuery();
                        boolean found = false;

                        while (rs.next()) {
                            found = true;
                            System.out.println(
                                rs.getInt("patient_id") + " | " +
                                rs.getString("patient_name") + " | " +
                                rs.getInt("age") + " | " +
                                rs.getString("disease") + " | " +
                                rs.getString("doctor_name")
                            );
                        }

                        if (!found) {
                            System.out.println("No Patients Found");
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    case 5: {
                        String sql = "UPDATE patients SET doctor_name = ? WHERE patient_id = ?";
                        PreparedStatement ps = con.prepareStatement(sql);

                        System.out.print("Enter Patient ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Doctor Name: ");
                        String doctor = sc.nextLine();

                        ps.setString(1, doctor);
                        ps.setInt(2, id);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Doctor Updated Successfully");
                        } else {
                            System.out.println("Patient Not Found");
                        }

                        ps.close();
                        break;
                    }

                    case 6: {
                        String sql = "DELETE FROM patients WHERE patient_id = ?";
                        PreparedStatement ps = con.prepareStatement(sql);

                        System.out.print("Enter Patient ID: ");
                        int id = sc.nextInt();

                        ps.setInt(1, id);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Patient Deleted Successfully");
                        } else {
                            System.out.println("Patient Not Found");
                        }

                        ps.close();
                        break;
                    }

                    case 7: {
                        String sql = "SELECT * FROM patients WHERE doctor_name = ?";
                        PreparedStatement ps = con.prepareStatement(sql);

                        System.out.print("Enter Doctor Name: ");
                        String doctor = sc.nextLine();

                        ps.setString(1, doctor);

                        ResultSet rs = ps.executeQuery();
                        boolean found = false;

                        while (rs.next()) {
                            found = true;
                            System.out.println(
                                rs.getInt("patient_id") + " | " +
                                rs.getString("patient_name") + " | " +
                                rs.getInt("age") + " | " +
                                rs.getString("disease") + " | " +
                                rs.getString("doctor_name")
                            );
                        }

                        if (!found) {
                            System.out.println("No Patients Found");
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    case 8:
                        con.close();
                        sc.close();
                        System.out.println("Program Exited");
                        return;

                    default:
                        System.out.println("Invalid Choice");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
