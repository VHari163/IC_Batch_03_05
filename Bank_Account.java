
import java.sql.*;
import java.util.*;

public class Bank_Account {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/HariTest";
        String username = "root";
        String password = "Hari@9515";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Connection Successful!");

            while (true) {

                System.out.println("\n1. Create a bank account");
                System.out.println("2. Display all bank accounts");
                System.out.println("3. Search account using ID");
                System.out.println("4. Deposit money");
                System.out.println("5. Withdraw money");
                System.out.println("6. Display updated balance");
                System.out.println("7. Exit");

                System.out.println("Enter your choice:");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:

                        String insert = "INSERT INTO bank_accounts (account_id, customer_name, account_type, balance) VALUES (?, ?, ?, ?)";

                        PreparedStatement pre = con.prepareStatement(insert);

                        System.out.println("Enter account ID:");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.println("Enter customer name:");
                        String name = sc.nextLine();

                        System.out.println("Enter account type:");
                        String type = sc.nextLine();

                        System.out.println("Enter initial balance:");
                        double balance = sc.nextDouble();

                        pre.setInt(1, id);
                        pre.setString(2, name);
                        pre.setString(3, type);
                        pre.setDouble(4, balance);

                        int inserted = pre.executeUpdate();

                        if (inserted > 0) {
                            System.out.println("Bank Account Created Successfully!");
                        }

                        break;

                    case 2:

                        String query1 = "SELECT * FROM bank_accounts";

                        Statement st1 = con.createStatement();

                        ResultSet rs1 = st1.executeQuery(query1);

                        boolean found1 = false;

                        while (rs1.next()) {

                            found1 = true;

                            System.out.println("\nAccount ID: " + rs1.getInt("account_id"));
                            System.out.println("Customer Name: " + rs1.getString("customer_name"));
                            System.out.println("Account Type: " + rs1.getString("account_type"));
                            System.out.println("Balance: " + rs1.getDouble("balance"));

                            System.out.println("--------------------------------");
                        }

                        if (!found1) {
                            System.out.println("No Bank Accounts Found!");
                        }

                        break;

                    case 3:

                        System.out.println("Enter account ID:");
                        int searchId = sc.nextInt();

                        String query2 = "SELECT * FROM bank_accounts WHERE account_id = ?";

                        PreparedStatement pre1 = con.prepareStatement(query2);

                        pre1.setInt(1, searchId);

                        ResultSet rs2 = pre1.executeQuery();

                        if (rs2.next()) {

                            System.out.println("\nAccount ID: " + rs2.getInt("account_id"));
                            System.out.println("Customer Name: " + rs2.getString("customer_name"));
                            System.out.println("Account Type: " + rs2.getString("account_type"));
                            System.out.println("Balance: " + rs2.getDouble("balance"));

                        } else {
                            System.out.println("Account Not Found!");
                        }

                        break;

                    case 4:

                        System.out.println("Enter account ID:");
                        int depositId = sc.nextInt();

                        System.out.println("Enter deposit amount:");
                        double deposit = sc.nextDouble();

                        if (deposit <= 0) {
                            System.out.println("Enter a valid deposit amount!");
                            break;
                        }

                        String depositQuery = "UPDATE bank_accounts SET balance = balance + ? WHERE account_id = ?";

                        PreparedStatement pre2 = con.prepareStatement(depositQuery);

                        pre2.setDouble(1, deposit);
                        pre2.setInt(2, depositId);

                        int deposited = pre2.executeUpdate();

                        if (deposited > 0) {
                            System.out.println("Money Deposited Successfully!");
                        } else {
                            System.out.println("Account Not Found!");
                        }

                        break;

                    case 5:

                        System.out.println("Enter account ID:");
                        int withdrawId = sc.nextInt();

                        System.out.println("Enter withdrawal amount:");
                        double withdraw = sc.nextDouble();

                        if (withdraw <= 0) {
                            System.out.println("Enter a valid withdrawal amount!");
                            break;
                        }

                        String withdrawQuery = "UPDATE bank_accounts SET balance = balance - ? WHERE account_id = ? AND balance >= ?";

                        PreparedStatement pre3 = con.prepareStatement(withdrawQuery);

                        pre3.setDouble(1, withdraw);
                        pre3.setInt(2, withdrawId);
                        pre3.setDouble(3, withdraw);

                        int withdrawn = pre3.executeUpdate();

                        if (withdrawn > 0) {
                            System.out.println("Money Withdrawn Successfully!");
                        } else {

                            String checkQuery = "SELECT balance FROM bank_accounts WHERE account_id = ?";

                            PreparedStatement check = con.prepareStatement(checkQuery);

                            check.setInt(1, withdrawId);

                            ResultSet checkRs = check.executeQuery();

                            if (checkRs.next()) {
                                System.out.println("Insufficient Balance!");
                            } else {
                                System.out.println("Account Not Found!");
                            }
                        }

                        break;

                    case 6:

                        System.out.println("Enter account ID:");
                        int balanceId = sc.nextInt();

                        String query3 = "SELECT balance FROM bank_accounts WHERE account_id = ?";

                        PreparedStatement pre4 = con.prepareStatement(query3);

                        pre4.setInt(1, balanceId);

                        ResultSet rs3 = pre4.executeQuery();

                        if (rs3.next()) {
                            System.out.println("Updated Balance: " + rs3.getDouble("balance"));
                        } else {
                            System.out.println("Account Not Found!");
                        }

                        break;

                    case 7:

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

  
