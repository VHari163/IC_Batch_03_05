
import java.sql.*;
import java.util.*;

public class books {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/HariTest";
        String username = "root";
        String password = "Hari@9515";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Connection Successful!");

            while (true) {

                System.out.println("\n1. Add new books");
                System.out.println("2. Display all books");
                System.out.println("3. Search book using ID");
                System.out.println("4. Search books using author name");
                System.out.println("5. Display books by category");
                System.out.println("6. Update available copies");
                System.out.println("7. Display books with zero available copies");
                System.out.println("8. Exit");

                System.out.println("Enter your choice:");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:

                        String insert = "INSERT INTO books (book_id, book_name, author, category, available_copies) VALUES (?, ?, ?, ?, ?)";

                        PreparedStatement pre = con.prepareStatement(insert);

                        System.out.println("Enter book ID:");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.println("Enter book name:");
                        String name = sc.nextLine();

                        System.out.println("Enter author name:");
                        String author = sc.nextLine();

                        System.out.println("Enter category:");
                        String category = sc.nextLine();

                        System.out.println("Enter available copies:");
                        int copies = sc.nextInt();

                        if (copies < 0) {
                            System.out.println("Available copies cannot be negative!");
                            break;
                        }

                        pre.setInt(1, id);
                        pre.setString(2, name);
                        pre.setString(3, author);
                        pre.setString(4, category);
                        pre.setInt(5, copies);

                        int inserted = pre.executeUpdate();

                        if (inserted > 0) {
                            System.out.println("Book Added Successfully!");
                        }

                        break;

                    case 2:

                        String query1 = "SELECT * FROM books";

                        Statement st1 = con.createStatement();

                        ResultSet rs1 = st1.executeQuery(query1);

                        boolean found1 = false;

                        while (rs1.next()) {

                            found1 = true;

                            System.out.println("\nBook ID: " + rs1.getInt("book_id"));
                            System.out.println("Book Name: " + rs1.getString("book_name"));
                            System.out.println("Author: " + rs1.getString("author"));
                            System.out.println("Category: " + rs1.getString("category"));
                            System.out.println("Available Copies: " + rs1.getInt("available_copies"));

                            System.out.println("--------------------------------");
                        }

                        if (!found1) {
                            System.out.println("No Books Found!");
                        }

                        break;

                    case 3:

                        System.out.println("Enter book ID:");
                        int searchId = sc.nextInt();

                        String query2 = "SELECT * FROM books WHERE book_id = ?";

                        PreparedStatement pre1 = con.prepareStatement(query2);

                        pre1.setInt(1, searchId);

                        ResultSet rs2 = pre1.executeQuery();

                        if (rs2.next()) {

                            System.out.println("\nBook ID: " + rs2.getInt("book_id"));
                            System.out.println("Book Name: " + rs2.getString("book_name"));
                            System.out.println("Author: " + rs2.getString("author"));
                            System.out.println("Category: " + rs2.getString("category"));
                            System.out.println("Available Copies: " + rs2.getInt("available_copies"));

                        } else {
                            System.out.println("Book Not Found!");
                        }

                        break;

                    case 4:

                        System.out.println("Enter author name:");
                        String searchAuthor = sc.nextLine();

                        String query3 = "SELECT * FROM books WHERE author = ?";

                        PreparedStatement pre2 = con.prepareStatement(query3);

                        pre2.setString(1, searchAuthor);

                        ResultSet rs3 = pre2.executeQuery();

                        boolean found2 = false;

                        while (rs3.next()) {

                            found2 = true;

                            System.out.println("\nBook ID: " + rs3.getInt("book_id"));
                            System.out.println("Book Name: " + rs3.getString("book_name"));
                            System.out.println("Author: " + rs3.getString("author"));
                            System.out.println("Category: " + rs3.getString("category"));
                            System.out.println("Available Copies: " + rs3.getInt("available_copies"));

                            System.out.println("--------------------------------");
                        }

                        if (!found2) {
                            System.out.println("No Books Found for This Author!");
                        }

                        break;

                    case 5:

                        System.out.println("Enter category:");
                        String searchCategory = sc.nextLine();

                        String query4 = "SELECT * FROM books WHERE category = ?";

                        PreparedStatement pre3 = con.prepareStatement(query4);

                        pre3.setString(1, searchCategory);

                        ResultSet rs4 = pre3.executeQuery();

                        boolean found3 = false;

                        while (rs4.next()) {

                            found3 = true;

                            System.out.println("\nBook ID: " + rs4.getInt("book_id"));
                            System.out.println("Book Name: " + rs4.getString("book_name"));
                            System.out.println("Author: " + rs4.getString("author"));
                            System.out.println("Category: " + rs4.getString("category"));
                            System.out.println("Available Copies: " + rs4.getInt("available_copies"));

                            System.out.println("--------------------------------");
                        }

                        if (!found3) {
                            System.out.println("No Books Found in This Category!");
                        }

                        break;

                    case 6:

                        System.out.println("Enter book ID:");
                        int updateId = sc.nextInt();

                        System.out.println("Enter new available copies:");
                        int newCopies = sc.nextInt();

                        if (newCopies < 0) {
                            System.out.println("Available copies cannot be negative!");
                            break;
                        }

                        String update = "UPDATE books SET available_copies = ? WHERE book_id = ?";

                        PreparedStatement pre4 = con.prepareStatement(update);

                        pre4.setInt(1, newCopies);
                        pre4.setInt(2, updateId);

                        int updated = pre4.executeUpdate();

                        if (updated > 0) {
                            System.out.println("Available Copies Updated Successfully!");
                        } else {
                            System.out.println("Book ID Not Found!");
                        }

                        break;

                    case 7:

                        String query5 = "SELECT * FROM books WHERE available_copies = 0";

                        Statement st2 = con.createStatement();

                        ResultSet rs5 = st2.executeQuery(query5);

                        boolean found4 = false;

                        while (rs5.next()) {

                            found4 = true;

                            System.out.println("\nBook ID: " + rs5.getInt("book_id"));
                            System.out.println("Book Name: " + rs5.getString("book_name"));
                            System.out.println("Author: " + rs5.getString("author"));
                            System.out.println("Category: " + rs5.getString("category"));
                            System.out.println("Available Copies: " + rs5.getInt("available_copies"));

                            System.out.println("--------------------------------");
                        }

                        if (!found4) {
                            System.out.println("All Books Are Available!");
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
