package ui;

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;

import javax.swing.table.DefaultTableModel;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import java.util.List;
import java.sql.SQLException;

import dao.StudentDAO;
import model.Student;
import ui.DashboardFrame;
public class SearchStudentFrame extends JFrame{
	
	private JTextField searchField;

	private JButton searchButton;
	private JButton homeButton;

	private JTable studentTable;

	private DefaultTableModel tableModel;
	public SearchStudentFrame(DashboardFrame dashboard) {

	    setTitle("Search Students");

	    setSize(800, 500);

	    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

	    setLocationRelativeTo(null);

	    setLayout(new BorderLayout());

	    JPanel searchPanel = new JPanel();

	    searchPanel.setLayout(new FlowLayout());

	    searchField = new JTextField(25);

	    searchButton = new JButton("Search");
	    homeButton = new JButton("Home");
		homeButton.addActionListener(e ->{
			dispose();
			dashboard.setVisible(true);
		});
	    

	    searchPanel.add(searchField);

	    searchPanel.add(searchButton);
	    searchPanel.add(homeButton);

	    add(searchPanel, BorderLayout.NORTH);

	    String[] columns = {
	        "ID", "Name", "Email", "Course", "Phone", "Enrollment Date"
	    };

	    tableModel = new DefaultTableModel(columns, 0) {

	        @Override
	        public boolean isCellEditable(int row, int column) {
	            return false;
	        }

	    };

	    studentTable = new JTable(tableModel);

	    JScrollPane scrollPane = new JScrollPane(studentTable);

	    add(scrollPane, BorderLayout.CENTER);
	    searchButton.addActionListener(e -> searchStudents());
	    setVisible(true);
	}

	private void searchStudents() {

	    String keyword = searchField.getText().trim();

	    tableModel.setRowCount(0);

	    if (keyword.isEmpty()) {

	        JOptionPane.showMessageDialog(this,
	                "Please enter a name, email or course!");

	        return;
	    }

	    StudentDAO studentDAO = new StudentDAO();

	    try {

	        List<Student> students = studentDAO.searchStudents(keyword);

	        for (Student student : students) {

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

	        if (students.isEmpty()) {

	            JOptionPane.showMessageDialog(this,
	                    "No students found!");

	        }

	    } catch (SQLException e) {

	        JOptionPane.showMessageDialog(this,
	                "Database Error: " + e.getMessage());

	        e.printStackTrace();
	    }
	}
}
