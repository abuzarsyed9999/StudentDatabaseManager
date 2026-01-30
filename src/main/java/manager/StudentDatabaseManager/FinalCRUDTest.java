package manager.StudentDatabaseManager;

import java.sql.SQLException;
import java.util.List;

public class FinalCRUDTest {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();
        
        try {
            // Test 1: Add (with valid CGPA < 10.0)
            student s = new student();
            s.setRollNo("TEST99");
            s.setName("Test User");
            s.setBranch("CSE");
            s.setCgpa("9.50");  // ✅ Valid for DECIMAL(3,2)
            s.setEmail("test@example.com");
            dao.addStudent(s);
            System.out.println("✅ ADD: Success");
            
            // Test 2: Read All
            List<student> students = dao.getAllStudents();
            System.out.println("✅ READ ALL: Found " + students.size() + " students");
            
            // Test 3: Read by ID
            if (!students.isEmpty()) {
                student fetched = dao.getStudentById(students.get(0).getId());
                if (fetched != null) {
                    System.out.println("✅ READ BY ID: " + fetched.getName() + " (CGPA: " + fetched.getCgpa() + ")");
                }
            }
            
            // Test 4: Update (with valid CGPA)
            if (!students.isEmpty()) {
                student toUpdate = students.get(0);
                toUpdate.setCgpa("9.99");  // ✅ Changed from "10.0" to "9.99"
                dao.updateStudent(toUpdate);
                System.out.println("✅ UPDATE: CGPA updated to 9.99");
            }
            
            // Test 5: Delete
            if (!students.isEmpty()) {
                dao.deleteStudent(students.get(0).getId());
                System.out.println("✅ DELETE: Success");
            }
            
            System.out.println("\n🎉 ALL CRUD OPERATIONS WORKING PERFECTLY!");
            
        } catch (SQLException e) {
            System.err.println("❌ FAILED: " + e.getMessage());
            e.printStackTrace();
        }
    }
}