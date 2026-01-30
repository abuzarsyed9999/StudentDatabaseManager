package manager.StudentDatabaseManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    private Connection getConnection() throws SQLException {
        return DBConnection.getConnection();
    }
    
    // CREATE
    public void addStudent(student stud1) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        String sql = "INSERT INTO students (roll_no, name, branch, cgpa, email) VALUES (?, ?, ?, ?, ?)";
        try {
            conn = getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, stud1.getRollNo());
            stmt.setString(2, stud1.getName());
            stmt.setString(3, stud1.getBranch());
            stmt.setString(4, stud1.getCgpa());
            stmt.setString(5, stud1.getEmail());
            stmt.executeUpdate();
            System.out.println("student added succesfully ");
        } catch (SQLException e) {
            System.err.println("error in adding student: " + e.getMessage());
            throw e;
        } finally {
            if (stmt != null) {
                try { stmt.close(); } catch (SQLException e) { System.out.println(e.getMessage()); }
            }
            if (conn != null) {
                try { conn.close(); } catch (SQLException e) { System.out.println(e.getMessage()); }
            }
        }
    }
    
    // READ ALL ✅ FIXED COLUMN NAME
    public List<student> getAllStudents() throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<student> students = new ArrayList<>();
        try {
            String sql = "SELECT * FROM students ORDER BY id DESC";
            conn = getConnection();
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();
            while (rs.next()) {
                student std = new student();
                std.setId(rs.getInt("id"));
                std.setRollNo(rs.getString("roll_no"));  // ✅ FIXED: "roll_no" NOT "rollNo"
                std.setName(rs.getString("name"));
                std.setBranch(rs.getString("branch"));
                std.setCgpa(rs.getString("cgpa"));
                std.setEmail(rs.getString("email"));
                students.add(std);
            }
        } catch (SQLException e) {
            System.err.println("error fetching students: " + e.getMessage());
            throw e;
        } finally {
            if (rs != null) {
                try { rs.close(); } catch (SQLException e) { System.out.println(e.getMessage()); }
            }
            if (stmt != null) {
                try { stmt.close(); } catch (SQLException e) { System.out.println(e.getMessage()); }
            }
            if (conn != null) {
                try { conn.close(); } catch (SQLException e) { System.out.println(e.getMessage()); }
            }
        }
        return students;
    }
    
    // UPDATE ✅ ADDED RE-THROW
    public void updateStudent(student std) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        try {
            conn = getConnection();
            String sql = "UPDATE students SET roll_no = ?, name = ?, branch = ?, cgpa = ?, email = ? WHERE id = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, std.getRollNo());
            stmt.setString(2, std.getName());
            stmt.setString(3, std.getBranch());
            stmt.setString(4, std.getCgpa());
            stmt.setString(5, std.getEmail());
            stmt.setInt(6, std.getId());
            stmt.executeUpdate();
            System.out.println("student updated succesfully ");
        } catch (SQLException e) {
            System.err.println("error updating student: " + e.getMessage());
            throw e;  // ✅ ADDED: Prevent silent failures
        } finally {
            if (stmt != null) {
                try { stmt.close(); } catch (SQLException e) { System.out.println(e.getMessage()); }
            }
            if (conn != null) {
                try { conn.close(); } catch (SQLException e) { System.out.println(e.getMessage()); }
            }
        }
    }
    
    // DELETE
    public void deleteStudent(int id) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        try {
            String sql = "DELETE FROM students WHERE id = ?";
            conn = getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("student deleted succesfully ");
        } catch (SQLException e) {
            System.err.println("error deleting student: " + e.getMessage());
            throw e;
        } finally {
            if (stmt != null) {
                try { stmt.close(); } catch (SQLException e) { System.out.println(e.getMessage()); }
            }
            if (conn != null) {
                try { conn.close(); } catch (SQLException e) { System.out.println(e.getMessage()); }
            }
        }
    }
    
    // READ BY ID ✅ FIXED COLUMN NAME
    public student getStudentById(int id) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        student stud = null;
        try {
            conn = getConnection();
            String sql = "SELECT * FROM students WHERE id = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            rs = stmt.executeQuery();
            if (rs.next()) {
                stud = new student();
                stud.setId(rs.getInt("id"));
                stud.setRollNo(rs.getString("roll_no"));  // ✅ FIXED: "roll_no" NOT "rollNo"
                stud.setName(rs.getString("name"));
                stud.setBranch(rs.getString("branch"));
                stud.setCgpa(rs.getString("cgpa"));
                stud.setEmail(rs.getString("email"));
            }
        } catch (SQLException e) {
            System.err.println("error fetching student by ID: " + e.getMessage());
            throw e;
        } finally {
            if (rs != null) {
                try { rs.close(); } catch (SQLException e) { System.out.println(e.getMessage()); }
            }
            if (stmt != null) {
                try { stmt.close(); } catch (SQLException e) { System.out.println(e.getMessage()); }
            }
            if (conn != null) {
                try { conn.close(); } catch (SQLException e) { System.out.println(e.getMessage()); }
            }
        }
        return stud;
    }
}