package ui;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;

import javax.swing.table.DefaultTableModel;

import java.awt.FlowLayout;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.MouseEvent;
import java.util.List;
import java.sql.SQLException;

import dao.StudentDAO;
import dao.UserDAO;
import model.Student;
import model.User;
import ui.DashboardFrame;
public class StudentFrame extends JFrame{
	private JTextField nameField;
	private JTextField emailField;
	private JTextField courseField;
	private JTextField phoneField;
	private JTextField dateField;
	
	private JLabel studentNameLabel;
	private JLabel studentEmaillabel;
	private JLabel studentCourseLabel;
	private JLabel studentPhoneLabel;
	private JLabel studentDateLabel;

	private JButton addButton;
	private JButton updateButton;
	private JButton deleteButton;
	private JButton clearButton;
	private JButton homeButton;

	private JTable studentTable;

	private DefaultTableModel tableModel;
	
	
	public StudentFrame(DashboardFrame dashboard) {
		setTitle("Student Management");
		setSize(800,600);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());
		
		JPanel formPanel = new JPanel();
		formPanel.setLayout(new GridLayout(5,2,10,10));
		
		studentNameLabel = new JLabel("Student Name");
		studentEmaillabel = new JLabel("Email");
		studentCourseLabel = new JLabel("Course");
		studentPhoneLabel = new JLabel("Phone");
		studentDateLabel = new JLabel("Enrollment Date");
		
		nameField = new JTextField();
		emailField = new JTextField();
		courseField = new JTextField();
		phoneField = new JTextField();
		dateField = new JTextField();
		
		formPanel.add(studentNameLabel);
		formPanel.add(nameField);
		
		formPanel.add(studentEmaillabel);
		formPanel.add(emailField);
		
		formPanel.add(studentCourseLabel);
		formPanel.add(courseField);
		
		formPanel.add(studentPhoneLabel);
		formPanel.add(phoneField);
		
		formPanel.add(studentDateLabel);
		formPanel.add(dateField);
		
		add(formPanel, BorderLayout.NORTH);
		
		String[] columns = {
				"ID", "Name", "Email", "Course", "Phone", "Enrollment Date"
		};
		tableModel = new DefaultTableModel(columns,0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		studentTable = new JTable(tableModel);
		studentTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
		JScrollPane scrollPane = new JScrollPane(studentTable);
		add(scrollPane, BorderLayout.CENTER);
		
		studentTable.addMouseListener(new java.awt.event.MouseAdapter() {
			@Override
			public void mouseClicked(java.awt.event.MouseEvent e) {
				int selectedRow = studentTable.getSelectedRow();
				nameField.setText(tableModel.getValueAt(selectedRow,1).toString());
				emailField.setText(tableModel.getValueAt(selectedRow, 2).toString());
		        courseField.setText(tableModel.getValueAt(selectedRow, 3).toString());
		        phoneField.setText(tableModel.getValueAt(selectedRow, 4).toString());
		        dateField.setText(tableModel.getValueAt(selectedRow, 5).toString());
				
			}
		});
		
		
		
		JPanel buttonPanel = new JPanel();
		buttonPanel.setLayout(new FlowLayout());
		addButton = new JButton("Add");
		updateButton = new  JButton("Update");
		deleteButton = new JButton("Delete");
		clearButton = new JButton("Clear");
		homeButton = new JButton("Home");
		homeButton.addActionListener(e ->{
			dispose();
			dashboard.setVisible(true);
		});
		
		buttonPanel.add(addButton);
		buttonPanel.add(updateButton);
		buttonPanel.add(deleteButton);
		buttonPanel.add(clearButton);
		buttonPanel.add(homeButton);
		
		add(buttonPanel, BorderLayout.SOUTH);
		addButton.addActionListener(e -> addStudent());
		clearButton.addActionListener(e -> clearFields());
		updateButton.addActionListener(e -> updateStudent());
		deleteButton.addActionListener(e -> deleteStudent());
		loadStudents();
		
		setVisible(true);
	
	}
	
	private void loadStudents() {
		tableModel.setRowCount(0);
		StudentDAO studentDAO = new StudentDAO();
		try {
			List<Student> students = studentDAO.getAllStudents();
			
			for(Student student : students){
				Object[] row = {
						student.getStudentId(),
						student.getName(),
						student.getEmail(),
						student.getCourse(),
						student.getPhone(),
						student.getEnrollmentDate()
						
				};
				tableModel.addRow(row);
			}
			
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error Loading Students" + e.getMessage());
			e.printStackTrace();
		}
	}
	
	private void addStudent() {
		String name = nameField.getText().trim();
		String email = emailField.getText().trim();
		String course = courseField.getText().trim();
		String phone = phoneField.getText().trim();
		String date = dateField.getText().trim();
		
		if(name.isEmpty() || email.isEmpty() || course.isEmpty() || phone.isEmpty() || date.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Please fill all the details!");
			return;
		}
		try {
			java.sql.Date enrollmentdate = java.sql.Date.valueOf(date);
			
			Student student = new Student(0, name, email, course, phone, enrollmentdate);
			StudentDAO studentDAO = new StudentDAO();
			boolean result = studentDAO.addStudent(student);
			if(result) {
				JOptionPane.showMessageDialog(this, "Student added successfully!");
				loadStudents();
			}
			} catch (IllegalArgumentException e) {
				JOptionPane.showMessageDialog(this, "Invalid date Format Use: YYYY-MM-DD Format.");
		}catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Database Error");
			e.printStackTrace();
		}
	}
	
	private void clearFields() {

	    nameField.setText("");
	    emailField.setText("");
	    courseField.setText("");
	    phoneField.setText("");
	    dateField.setText("");

	}
	
	private void updateStudent() {

	    int selectedRow = studentTable.getSelectedRow();

	    if (selectedRow == -1) {

	        JOptionPane.showMessageDialog(this,
	                "Please select a student to update!");

	        return;
	    }

	    int studentId = (int) tableModel.getValueAt(selectedRow, 0);

	    String name = nameField.getText().trim();
	    String email = emailField.getText().trim();
	    String course = courseField.getText().trim();
	    String phone = phoneField.getText().trim();
	    String date = dateField.getText().trim();

	    if (name.isEmpty() || email.isEmpty() ||
	        course.isEmpty() || date.isEmpty()) {

	        JOptionPane.showMessageDialog(this,
	                "Please fill all required fields!");

	        return;
	    }

	    try {

	        java.sql.Date enrollmentDate = java.sql.Date.valueOf(date);

	        Student student = new Student(
	                studentId,
	                name,
	                email,
	                course,
	                phone,
	                enrollmentDate
	        );

	        StudentDAO studentDAO = new StudentDAO();

	        boolean result = studentDAO.updateStudent(student);

	        if (result) {

	            JOptionPane.showMessageDialog(this,
	                    "Student Updated Successfully!");

	            loadStudents();

	            clearFields();

	        } else {

	            JOptionPane.showMessageDialog(this,
	                    "Student Update Failed!");
	        }

	    } catch (IllegalArgumentException e) {

	        JOptionPane.showMessageDialog(this,
	                "Invalid date! Use YYYY-MM-DD format.");

	    } catch (SQLException e) {

	        JOptionPane.showMessageDialog(this,
	                "Database Error: " + e.getMessage());

	        e.printStackTrace();
	    }
	}

	
	private void deleteStudent() {

	    int selectedRow = studentTable.getSelectedRow();

	    if (selectedRow == -1) {

	        JOptionPane.showMessageDialog(this,
	                "Please select a student to delete!");

	        return;
	    }

	    int studentId = (int) tableModel.getValueAt(selectedRow, 0);

	    int choice = JOptionPane.showConfirmDialog(
	            this,
	            "Are you sure you want to delete this student?",
	            "Confirm Delete",
	            JOptionPane.YES_NO_OPTION
	    );

	    if (choice == JOptionPane.YES_OPTION) {

	        StudentDAO studentDAO = new StudentDAO();

	        try {

	            boolean result = studentDAO.deleteStudent(studentId);

	            if (result) {

	                JOptionPane.showMessageDialog(this,
	                        "Student Deleted Successfully!");

	                loadStudents();

	                clearFields();

	            } else {

	                JOptionPane.showMessageDialog(this,
	                        "Student Deletion Failed!");
	            }

	        } catch (SQLException e) {

	            JOptionPane.showMessageDialog(this,
	                    "Database Error: " + e.getMessage());

	            e.printStackTrace();
	        }
	    }
	}
	
	
}
