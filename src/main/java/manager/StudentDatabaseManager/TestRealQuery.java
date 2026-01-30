package manager.StudentDatabaseManager;
import java.sql.*;
public class TestRealQuery {
    public static void main(String[] args) {
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM students LIMIT 2")) {
            
            System.out.println("✅ Database + Table EXISTS! Here are your students:\n");
            while (rs.next()) {
                System.out.printf("ID: %d | Roll: %s | Name: %s | Branch: %s | CGPA: %.2f%n",
                    rs.getInt("id"),
                    rs.getString("roll_No"),
                    rs.getString("name"),
                    rs.getString("branch"),
                    rs.getDouble("cgpa")
                );
            }
        } catch (SQLException e) {
            System.err.println(" ERROR: " + e.getMessage());
            if (e.getMessage().contains("Unknown database")) {
                System.err.println("\n ACTION REQUIRED: Database 'studentdb' does NOT exist!");
                System.err.println(" You MUST create it in MySQL Workbench (see next steps)");
            } else if (e.getMessage().contains("doesn't exist")) {
                System.err.println("\n ACTION REQUIRED: Table 'students' does NOT exist!");
                System.err.println(" You MUST create the table (see next steps)");
            }
        }
    }
}