package model;

public class User {
	private int userId;
	private String username;
	private String email;
	private String paswordHash;
	public User(int userId, String username, String email, String paswordHash) {
		super();
		this.userId = userId;
		this.username = username;
		this.email = email;
		this.paswordHash = paswordHash;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPaswordHash() {
		return paswordHash;
	}
	public void setPaswordHash(String paswordHash) {
		this.paswordHash = paswordHash;
	}
	
	
	

}
