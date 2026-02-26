package smartstudent;

import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
	//Add Student
	public boolean addStudent(Student student){
		String sql = "insert into student(name,roll_no,department,email,phone,marks) values(?,?,?,?,?,?)";
		try(Connection connection = DatabaseConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(sql)){
			ps.setString(1, student.getName());
			ps.setInt(2, student.getRollno());
			ps.setString(3, student.getDepartment());
			ps.setString(4, student.getEmail());
			ps.setString(5, student.getPhone());
			ps.setDouble(6, student.getMarks());
			
			return ps.executeUpdate() > 0;			
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	//Get All students
	public List<Student> getAllStudents(){
		List<Student> list = new ArrayList<Student>();
		String sql = "select * from student";
		try(Connection connection = DatabaseConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while(rs.next()) {
				Student s = new Student(
						rs.getInt("id"),
						rs.getString("name"),
						rs.getInt("roll_no"),
						rs.getString("department"),
						rs.getString("email"),
						rs.getString("phone"),
						rs.getDouble("marks")
						);
				list.add(s);
			}
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	//Get Student by id
	public Student getStudentById(int id) {
		Student s = null;
		String sql = "select * from student where id=?";
		try(Connection connection = DatabaseConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(sql)){
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				s = new Student(
						rs.getInt("id"),
						rs.getString("name"),
						rs.getInt("roll_no"),
						rs.getString("department"),
						rs.getString("email"),
						rs.getString("phone"),
						rs.getDouble("marks")
						);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return s;
	}
	
	//Get Student by rollNo
	public Student getStudentByRollNo(int roll_no) {
		Student s = null;
		String sql = "select * from student where roll_no=?";
		try(Connection connection = DatabaseConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(sql)){
				ps.setInt(1, roll_no);
				ResultSet rs = ps.executeQuery();
				if(rs.next()) {
					s = new Student(
							rs.getInt("id"),
							rs.getString("name"),
							rs.getInt("roll_no"),
							rs.getString("department"),
							rs.getString("email"),
							rs.getString("phone"),
							rs.getDouble("marks")
							);
				}
				
			} catch (Exception e) {
				e.printStackTrace();
			}
			return s;
	}
	
	//Get Student by name
	public Student getStudentByName(String name) {
		Student s = null;
		String sql = "select * from student where name=?";
		try(Connection connection = DatabaseConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(sql)){
			ps.setString(1, name);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				s = new Student(
						rs.getInt("id"),
						rs.getString("name"),
						rs.getInt("roll_no"),
						rs.getString("department"),
						rs.getString("email"),
						rs.getString("phone"),
						rs.getDouble("marks")
						);
			}
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return s;
	}
	
	//Get Student by Department 
	public Student getStudentByDepartment(String department) {
		Student s = null;
		String sql = "select * from student where department=?";
		try(Connection connection = DatabaseConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(sql)){
			ps.setString(1, department);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				s = new Student(
						rs.getInt("id"),
						rs.getString("name"),
						rs.getInt("roll_no"),
						rs.getString("department"),
						rs.getString("email"),
						rs.getString("phone"),
						rs.getDouble("marks")
						);
			}
			
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return s;
	}
	
	//update student
	public boolean updateStudent(Student s){
		String sql = "update student set name=?,roll_no=?,department=?,email=?,phone=?,marks=? where id = ?";
		try(Connection connection = DatabaseConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(sql)){
			ps.setString(1, s.getName());
			ps.setInt(2, s.getRollno());
			ps.setString(3, s.getDepartment());
			ps.setString(4, s.getEmail());
			ps.setString(5, s.getPhone());
			ps.setDouble(6, s.getMarks());
			ps.setInt(7, s.getId());
			
			return ps.executeUpdate() > 0;
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	//delete student
	public boolean deleteStudent(int id) {
		String sql = "delete from student where id=?";
		try(Connection connection = DatabaseConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(sql)) {
			ps.setInt(1, id);
			return ps.executeUpdate() > 0;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	//Total student in table
	public int totalStudent() {
		int totalStudent = 0;
		String sql = "select count(*) from student";
		try(
			Connection connection = DatabaseConnection.getConnection();
			PreparedStatement ps = connection.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();){
			if(rs.next()) {
				totalStudent = rs.getInt(1);
			}
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return totalStudent;
	}
	
	//highest mark student
	public int highestMark() {
		int highestMarks = 0;
		String sql = "select max(marks) as highest_marks from student";
		try(Connection connection = DatabaseConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(sql);
				ResultSet rs = ps.executeQuery();){
			if(rs.next()) {
				highestMarks = rs.getInt("highest_marks");
			}
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return highestMarks;
	}
	
	//lowest mark
	public int lowestMark() {
		int lowestMarks = 0;
		String sql = "select min(marks) as lowest_marks from student";
		try(Connection connection = DatabaseConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(sql);
				ResultSet rs = ps.executeQuery();){
			if(rs.next()) {
				lowestMarks = rs.getInt("lowest_marks");
			}
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return lowestMarks;
	}
	
	//Each department student
	public void departmentStudent() {
		String sql = "select department,count(*) as total_students from student group by department";
		try(Connection connection = DatabaseConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(sql);
				ResultSet rs = ps.executeQuery();){
			while(rs.next()) {
				String department = rs.getString("department");
				int totalStudents = rs.getInt("total_students");
				System.err.println(department+" : "+ totalStudents);
			}
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}
	//student CSV file
	public void studentCSVFile() {
		String sql = "select * from student";
		try(Connection connection = DatabaseConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(sql);
				ResultSet rs = ps.executeQuery();
				FileWriter csvWriter = new FileWriter("C:\\Users\\Sarada prasanna\\OneDrive\\Desktop\\SmartStudent\\SmartStudent\\src\\smartstudent\\students.csv")){
			csvWriter.append("id,name,roll_no,department,email,phone,marks");
			while(rs.next()) {
				csvWriter.append(rs.getInt("id")+",")
						.append(rs.getString("name")+",")
						.append(rs.getInt("roll_no")+",")
						.append(rs.getString("department")+",")
						.append(rs.getString("email")+",")
						.append(rs.getString("phone")+",")
						.append(rs.getDouble("marks")+"\n");
			}
			System.out.println("CSV file created successfully");
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}
	
	//mark wise student
	public void markWiseStudent() {
		String sql = "select id,name,roll_no,department,email,phone,marks, case when marks >= 90 then 'A' when marks >=75 then 'B' when marks >= 60 then 'C' else 'D' end as grade from student order by marks desc";
		try(Connection connection = DatabaseConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(sql);
				ResultSet rs = ps.executeQuery();){
			System.out.println("id\tName\troll_no\tdepartment\temail\tphone\tmarks\tgrade");
			System.out.println("--------------------------------------------------");
			while(rs.next()) {
				System.out.println(
						rs.getInt("id")+"\t"+
						rs.getString("name")+"\t"+
						rs.getInt("roll_no")+"\t"+
						rs.getString("department")+"\t"+
						rs.getString("email")+"\t"+
						rs.getString("phone")+"\t"+
						rs.getDouble("marks")+"\t"+
						rs.getString("grade"));
			}
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}
	
	//Search Student By marks
	public void searchStudentByMarksRange(double minMarks,double maxMarks) {
		String sql = "select * from student where marks between ? and ?";
		try(Connection connection = DatabaseConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(sql);){
			ps.setDouble(1, minMarks);
			ps.setDouble(2, maxMarks);
			ResultSet rs = ps.executeQuery();
			System.out.println("id\tName\troll_no\tdepartment\temail\tphone\tmarks");
			System.out.println("--------------------------------------------------");
			while(rs.next()) {
				System.out.println(
						rs.getInt("id")+"\t"+
						rs.getString("name")+"\t"+
						rs.getInt("roll_no")+"\t"+
						rs.getString("department")+"\t"+
						rs.getString("email")+"\t"+
						rs.getString("phone")+"\t"+
						rs.getDouble("marks"));
			}
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}
	
}
