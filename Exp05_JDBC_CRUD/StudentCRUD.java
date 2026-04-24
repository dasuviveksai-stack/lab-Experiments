import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class StudentCRUD {
    static final String URL = "jdbc:mysql://localhost:3306/studentdb";
    static final String USER = "root";
    static final String PASSWORD = "YOUR_PASSWORD";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement stmt = con.createStatement();

            while (true) {
                System.out.println("\nChoose option:");
                System.out.println("1. Insert");
                System.out.println("2. View");
                System.out.println("3. Update");
                System.out.println("4. Delete");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();
                        System.out.print("Enter Marks: ");
                        int marks = sc.nextInt();

                        PreparedStatement insertStmt = con.prepareStatement(
                                "INSERT INTO students(name, email, marks) VALUES (?, ?, ?)");
                        insertStmt.setString(1, name);
                        insertStmt.setString(2, email);
                        insertStmt.setInt(3, marks);
                        insertStmt.executeUpdate();
                        System.out.println("Record Inserted!");
                        break;

                    case 2:
                        ResultSet rs = stmt.executeQuery("SELECT * FROM students");
                        while (rs.next()) {
                            System.out.println(
                                    rs.getInt("id") + " | " +
                                    rs.getString("name") + " | " +
                                    rs.getString("email") + " | " +
                                    rs.getInt("marks"));
                        }
                        break;

                    case 3:
                        System.out.print("Enter Student ID to Update: ");
                        int updateId = sc.nextInt();
                        System.out.print("Enter New Marks: ");
                        int newMarks = sc.nextInt();

                        PreparedStatement updateStmt = con.prepareStatement(
                                "UPDATE students SET marks=? WHERE id=?");
                        updateStmt.setInt(1, newMarks);
                        updateStmt.setInt(2, updateId);
                        updateStmt.executeUpdate();
                        System.out.println("Record Updated!");
                        break;

                    case 4:
                        System.out.print("Enter ID to delete: ");
                        int deleteId = sc.nextInt();
                        stmt.executeUpdate("DELETE FROM students WHERE id=" + deleteId);
                        System.out.println("Record Deleted!");
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        con.close();
                        sc.close();
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
