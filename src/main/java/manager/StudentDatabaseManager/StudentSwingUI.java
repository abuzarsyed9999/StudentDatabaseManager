package manager.StudentDatabaseManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.List;

public class StudentSwingUI {
    
    private JFrame frame;
    private JTable table;
    private DefaultTableModel tableModel;
    private StudentDAO dao = new StudentDAO();
    
    private JTextField txtRollNo = new JTextField(15);
    private JTextField txtName = new JTextField(15);
    private JTextField txtBranch = new JTextField(15);
    private JTextField txtCgpa = new JTextField(15);
    private JTextField txtEmail = new JTextField(15);
    
    private JButton btnAdd = new JButton("➕ Add");
    private JButton btnUpdate = new JButton("✏️ Update");
    private JButton btnDelete = new JButton("🗑️ Delete");
    private JButton btnRefresh = new JButton("🔄 Refresh");
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StudentSwingUI().createAndShowGUI();
        });
    }
    
    private void createAndShowGUI() {
        // Create table model with columns
        tableModel = new DefaultTableModel(
            new Object[][] {}, 
            new String[] {"ID", "Roll No", "Name", "Branch", "CGPA", "Email"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };
        
        // Create table
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setFillsViewportHeight(true);
        table.setRowHeight(25);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        
        // Adjust column widths
        TableColumn idCol = table.getColumnModel().getColumn(0);
        idCol.setPreferredWidth(50);
        TableColumn rollCol = table.getColumnModel().getColumn(1);
        rollCol.setPreferredWidth(120);
        TableColumn nameCol = table.getColumnModel().getColumn(2);
        nameCol.setPreferredWidth(150);
        TableColumn branchCol = table.getColumnModel().getColumn(3);
        branchCol.setPreferredWidth(100);
        TableColumn cgpaCol = table.getColumnModel().getColumn(4);
        cgpaCol.setPreferredWidth(80);
        TableColumn emailCol = table.getColumnModel().getColumn(5);
        emailCol.setPreferredWidth(200);
        
        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("📝 Student Details"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Roll No:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        formPanel.add(txtRollNo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        formPanel.add(txtName, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Branch:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        formPanel.add(txtBranch, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("CGPA:"), gbc);
        gbc.gridx = 1; gbc.gridy = 3;
        formPanel.add(txtCgpa, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1; gbc.gridy = 4;
        formPanel.add(txtEmail, gbc);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        btnAdd.setBackground(new Color(76, 175, 80));   // Green
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setFont(new Font("Arial", Font.BOLD, 14));
        
        btnUpdate.setBackground(new Color(33, 150, 243)); // Blue
        btnUpdate.setForeground(Color.WHITE);
        btnUpdate.setFont(new Font("Arial", Font.BOLD, 14));
        
        btnDelete.setBackground(new Color(244, 67, 54));  // Red
        btnDelete.setForeground(Color.WHITE);
        btnDelete.setFont(new Font("Arial", Font.BOLD, 14));
        
        btnRefresh.setBackground(new Color(156, 39, 176)); // Purple
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setFont(new Font("Arial", Font.BOLD, 14));
        
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnRefresh);
        
        // Main content panel
        JPanel contentPanel = new JPanel(new BorderLayout(15, 15));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Header
        JLabel header = new JLabel("🎓 Student Database Manager", SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 24));
        header.setForeground(new Color(48, 63, 159));
        contentPanel.add(header, BorderLayout.NORTH);
        
        // Table panel
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("📋 Student Records"));
        contentPanel.add(scrollPane, BorderLayout.CENTER);
        
        // West panel (form + buttons)
        JPanel westPanel = new JPanel(new BorderLayout(10, 10));
        westPanel.add(formPanel, BorderLayout.NORTH);
        westPanel.add(buttonPanel, BorderLayout.SOUTH);
        contentPanel.add(westPanel, BorderLayout.WEST);
        
        // Frame setup
        frame = new JFrame("Student Manager - Swing UI");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 650);
        frame.setLocationRelativeTo(null); // Center on screen
        frame.getContentPane().add(contentPanel);
        
        // Load initial data
        loadStudents();
        
        // Setup button actions
        setupButtonActions();
        
        // Show frame
        frame.setVisible(true);
    }
    
    private void loadStudents() {
        tableModel.setRowCount(0); // Clear existing rows
        
        try {
            List<student> students = dao.getAllStudents();
            for (student s : students) {
                tableModel.addRow(new Object[] {
                    s.getId(),
                    s.getRollNo(),
                    s.getName(),
                    s.getBranch(),
                    s.getCgpa(),
                    s.getEmail()
                });
            }
            JOptionPane.showMessageDialog(frame, 
                "✅ Loaded " + students.size() + " students successfully!", 
                "Success", 
                JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(frame, 
                "❌ Database error: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    private void setupButtonActions() {
        // Add button
        btnAdd.addActionListener(e -> {
            if (txtRollNo.getText().trim().isEmpty() || txtName.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Roll No and Name are required!", "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            student s = new student();
            s.setRollNo(txtRollNo.getText().trim());
            s.setName(txtName.getText().trim());
            s.setBranch(txtBranch.getText().trim());
            s.setCgpa(txtCgpa.getText().trim());
            s.setEmail(txtEmail.getText().trim());
            
            try {
                dao.addStudent(s);
                JOptionPane.showMessageDialog(frame, "✅ Student added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm();
                loadStudents();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(frame, "❌ Error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        });
        
        // Update button
        btnUpdate.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(frame, "Please select a student to update!", "No Selection", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            int id = (int) table.getValueAt(selectedRow, 0);
            student s = new student();
            s.setId(id);
            s.setRollNo(txtRollNo.getText().trim());
            s.setName(txtName.getText().trim());
            s.setBranch(txtBranch.getText().trim());
            s.setCgpa(txtCgpa.getText().trim());
            s.setEmail(txtEmail.getText().trim());
            
            try {
                dao.updateStudent(s);
                JOptionPane.showMessageDialog(frame, "✅ Student updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm();
                loadStudents();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(frame, "❌ Error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        });
        
        // Delete button
        btnDelete.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(frame, "Please select a student to delete!", "No Selection", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            int confirm = JOptionPane.showConfirmDialog(frame, 
                "Are you sure you want to delete this student?", 
                "Confirm Delete", 
                JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                int id = (int) table.getValueAt(selectedRow, 0);
                try {
                    dao.deleteStudent(id);
                    JOptionPane.showMessageDialog(frame, "✅ Student deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    clearForm();
                    loadStudents();
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(frame, "❌ Error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
                    ex.printStackTrace();
                }
            }
        });
        
        // Refresh button
        btnRefresh.addActionListener(e -> loadStudents());
        
        // Table row selection listener (populate form when row clicked)
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow != -1) {
                    txtRollNo.setText(table.getValueAt(selectedRow, 1).toString());
                    txtName.setText(table.getValueAt(selectedRow, 2).toString());
                    txtBranch.setText(table.getValueAt(selectedRow, 3).toString());
                    txtCgpa.setText(table.getValueAt(selectedRow, 4).toString());
                    txtEmail.setText(table.getValueAt(selectedRow, 5).toString());
                }
            }
        });
    }
    
    private void clearForm() {
        txtRollNo.setText("");
        txtName.setText("");
        txtBranch.setText("");
        txtCgpa.setText("");
        txtEmail.setText("");
        table.clearSelection();
    }
}