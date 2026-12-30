package dao;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import db.DBConnection;
import model.Student;

public class StudentDAO {

	public boolean addStudent(Student student)throws SQLException{
		String sql ="insert into students(name, email, course, phone, enrollment_date) values(?,?,?,?,?)";
		
		try(Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1, student.getName());
			ps.setString(2, student.getEmail());
			ps.setString(3, student.getCourse());
			ps.setString(4, student.getPhone());
			ps.setDate(5, student.getEnrollmentDate());
			
			int rows = ps.executeUpdate();
			return rows>0;
		}
	}
	
	public List<Student> getAllStudents()throws SQLException{
		List<Student> students = new ArrayList<>();
		String sql = "select * from students";
		try(Connection con = DBConnection.getConnection(); 
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()){
			while(rs.next()) {
				Student student = new Student(
						rs.getInt("student_id"), 
						rs.getString("name"), 
						rs.getString("email"), 
						rs.getString("course"), 
						rs.getString("phone"), 
						rs.getDate("enrollment_date"));
				students.add(student);
			}
			}
		return students;
		}
	
	public boolean updateStudent(Student student)throws SQLException{
		String sql = "update students set name=?, email =?, course=?, phone=?, enrollment_date=? where student_id = ?";
		
		try(Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)){
			
			ps.setString(1, student.getName());
			ps.setString(2, student.getEmail());
			ps.setString(3, student.getCourse());
			ps.setString(4, student.getPhone());
			ps.setDate(5, student.getEnrollmentDate());
			ps.setInt(6, student.getStudentId());
			int rows = ps.executeUpdate();
			
			return rows >0;
		}
	}
	
	public boolean deleteStudent(int studentId) throws SQLException{
		String sql = "delete from students where student_id =?";
		try(Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)){
			ps.setInt(1	, studentId);
			
			int rows = ps.executeUpdate();
			return rows >0;
		}
	}
	
	public List<Student> searchStudents(String keyword) throws SQLException{
		List <Student>  students = new ArrayList<>();
		String sql = "select * from students where name like ? or email like ? or course like ?";
		
		try(Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1, "%" + keyword + "%");
			ps.setString(2, "%" + keyword + "%");
			ps.setString(3, "%" + keyword + "%");
			
			try(ResultSet rs= ps.executeQuery()){
				while (rs.next()) {
					Student student = new Student(
							rs.getInt("student_id"), 
							rs.getString("name"), 
							rs.getString("email"),
							rs.getString("course"), 
							rs.getString("phone"), 
							rs.getDate("enrollment_date"));
					students.add(student);
							
				}
			}
			return students;
			
		}
		
	}
	
}
