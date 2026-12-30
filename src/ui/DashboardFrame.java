package ui;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import ui.StudentFrame;
import ui.LoginFrame;


public class DashboardFrame extends JFrame {

	private JLabel welcomeLabel;
	private JButton button1;
	private JButton button2;
	private JButton button3;

	public DashboardFrame(String username) {
		setTitle("Student Management System");
		setSize(600, 400);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());
		welcomeLabel = new JLabel("Welcome "+ username);
		add(welcomeLabel, BorderLayout.NORTH);
		JPanel buttonPanel = new JPanel();
		buttonPanel.setLayout(new FlowLayout());
		button1 = new JButton("Manage Students");
		button1.addActionListener(e -> {

		    setVisible(false);

		    new StudentFrame(this);
		    new SearchStudentFrame(this);

		});
		button2 = new JButton("Search Students");
		button2.addActionListener(e -> {

		    new SearchStudentFrame(null);

		});
		button3 = new JButton("Logout");
		button3.addActionListener(e -> {
		    int choice = JOptionPane.showConfirmDialog(
		            this,
		            "Are you sure you want to logout?",
		            "Confirm Logout",
		            JOptionPane.YES_NO_OPTION
		    );
		    if (choice == JOptionPane.YES_OPTION) {
		        new LoginFrame();
		        dispose();
		    }
		});
		buttonPanel.add(button1);
		buttonPanel.add(button2);
		buttonPanel.add(button3);
		add(buttonPanel,BorderLayout.CENTER);
		setVisible(true);
		

	}

}
