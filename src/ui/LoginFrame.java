package ui;

import dao.UserDAO;
import model.User;
import util.PasswordUtil;
import java.sql.SQLException;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JOptionPane;

import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.TextField;

public class LoginFrame extends JFrame {

	private JTextField emailField;
	private JPasswordField passwordField;
	private JButton loginButton;

	public LoginFrame() {
		setTitle("Student Login");

		JPanel loginPanel = new JPanel();
		loginPanel.setLayout(new BoxLayout(loginPanel, BoxLayout.Y_AXIS));

		JLabel label1 = new JLabel("Email:");
		JLabel label2 = new JLabel("Password");
		emailField = new JTextField(20);
		passwordField = new JPasswordField(20);
		loginButton = new JButton("Login");
		loginButton.addActionListener(e -> {
			String email = emailField.getText().trim();
			String password = new String(passwordField.getPassword());
			if (email.isEmpty() || password.isEmpty()) {
				JOptionPane.showMessageDialog(this, "Please enter email and password!");
			} else {
				String hashedPassword = PasswordUtil.hashPassword(password);
				UserDAO userDAO = new UserDAO();
				try {
					User user = userDAO.loginUser(email, hashedPassword);
					if (user != null) {
						JOptionPane.showMessageDialog(this, "Login Success");
						new DashboardFrame(user.getUsername());
						dispose();
					} else {
						JOptionPane.showMessageDialog(this, "Invalid Email or Password!");
					}
				} catch (SQLException ex) {
					JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
					ex.printStackTrace();
				}
			}
		});

		loginPanel.add(label1);
		loginPanel.add(emailField);
		loginPanel.add(label2);
		loginPanel.add(passwordField);
		loginPanel.add(loginButton);
		loginPanel.setPreferredSize(new Dimension(300, 100));
		setLayout(new GridBagLayout());
		add(loginPanel);

		setSize(450, 300);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setVisible(true);
	}

}
