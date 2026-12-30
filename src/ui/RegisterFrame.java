package ui;

import javax.swing.JOptionPane;
import dao.UserDAO;
import model.User;
import util.PasswordUtil;
import java.sql.SQLException;

import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import javax.swing.BoxLayout;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class RegisterFrame extends JFrame {

	private JTextField usernameField;
	private JTextField emailField;
	private JPasswordField passwordField;

	private JButton registerButton;

	public RegisterFrame() {

		setTitle("Student Registration");

		JPanel formPanel = new JPanel();

		formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));

		JLabel label1 = new JLabel("Username:");
		usernameField = new JTextField(20);

		JLabel label2 = new JLabel("Email:");
		emailField = new JTextField(20);

		JLabel label3 = new JLabel("Password:");
		passwordField = new JPasswordField(20);

		registerButton = new JButton("Register");
		registerButton.addActionListener(e -> {

			String username = usernameField.getText().trim();
			String email = emailField.getText().trim();
			String password = new String(passwordField.getPassword());
			if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
				JOptionPane.showMessageDialog(this, "Please fill all fields!");
			} else {
				String hashedPassword = PasswordUtil.hashPassword(password);
				User user = new User(0, username, email, hashedPassword);
				UserDAO userDAO = new UserDAO();
				try {
					boolean success = userDAO.registerUser(user);
					if (success) {
						JOptionPane.showMessageDialog(this, "Registration Successful!");
						new LoginFrame();
						dispose();
					} else {
						JOptionPane.showMessageDialog(this, "Registration Failed!");
					}
				} catch (SQLException ex) {
					JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
					ex.printStackTrace();
				}
			}
		});

		formPanel.add(label1);
		formPanel.add(usernameField);

		formPanel.add(label2);
		formPanel.add(emailField);

		formPanel.add(label3);
		formPanel.add(passwordField);

		formPanel.add(registerButton);

		formPanel.setPreferredSize(new Dimension(300, 150));

		setLayout(new GridBagLayout());

		add(formPanel);

		setSize(400, 400);

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		setLocationRelativeTo(null);

		setVisible(true);
	}
}