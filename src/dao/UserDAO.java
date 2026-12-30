package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import db.DBConnection;
import model.User;

public class UserDAO {

	public boolean registerUser(User user) throws SQLException {

		String sql = " insert into users(username, email,password_hash) values(?,?,?)";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, user.getUsername());
			ps.setString(2, user.getEmail());
			ps.setString(3, user.getPaswordHash());

			int rows = ps.executeUpdate();

			return rows > 0;
		}

	}

	public User loginUser(String email, String passwordHash) throws SQLException {
		String sql = "select * from users where email =? and password_hash = ?";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, email);
			ps.setString(2, passwordHash);

			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					User user = new User(rs.getInt("user_id"), rs.getString("username"), rs.getString("email"),
							rs.getString("password_hash"));
					return user;
				}
			}
		}

		return null;
	}
}
