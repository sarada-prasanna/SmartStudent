package smartstudent;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import java.util.Scanner;

public class AdminServices {
	public boolean loginAdmin(String username,String password) {
		String sql = "select * from admin where username=? and password=?";
		try(Connection connection = DatabaseConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(sql)){
			ps.setString(1, username);
			ps.setString(2, password);
			
			ResultSet rs = ps.executeQuery();
			return rs.next();
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	public void consoleApp() {
		Scanner scanner = new Scanner(System.in);
		AdminServices adminServices = new AdminServices();
		
		System.out.println("-----------------------------");
		System.out.println("         SMART STUDENT       ");
		System.out.println("-----------------------------");
		System.out.print("Enter username : ");
		String username = scanner.next();
		
		System.out.print("Enter password :");
		String password = scanner.next();
		
		System.out.println();
		
		if(adminServices.loginAdmin(username, password)) {
			System.out.println("*****Admin Login successfully*****");
			StudentDAO studentDAO = new StudentDAO();
			boolean repeat = true;
			int choice;
			while(repeat) {
				System.out.println("1 . Add Student.");
				System.out.println("2 . View All Student.");
				System.out.println("3 . Update Student Details.");
				System.out.println("4 . Delete Student Details.");
				System.out.println("5 . Show total student.");
				System.out.println("6 . Show Highest mark.");
				System.out.println("7 . Show lowest mark.");
				System.out.println("8 . Each Department student count.");
				System.out.println("9 . Student CSV file creat.");
				System.out.println("10. Mark wise student.");
				System.out.println("11. Search Student By RollNo.");
				System.out.println("12. Search Student By name.");
				System.out.println("13. Search Student By Department.");
				System.out.println("14. Search Student By Marks.");
				
				System.out.println("Enter choice ???? ");
			
				choice = scanner.nextInt();
				switch(choice) {
				case 1:
					Student student = new Student();
					System.out.println("Enter Student name : ");
					student.setName(scanner.next());
					
					System.out.println("Enter Student roll no : ");
					student.setRollno(scanner.nextInt());
					
					System.out.println("Enter Student department : ");
					student.setDepartment(scanner.next());
					
					System.out.println("Enter Student email : ");
					student.setEmail(scanner.next());
					
					System.out.println("Enter Student phone :  ");
					student.setPhone(scanner.next());
					
					System.out.println("Enter Student marks : ");
					student.setMarks(scanner.nextDouble());
					
					boolean add = studentDAO.addStudent(student);
					if(add == true) {
						System.out.println("student add successfully ");
					}
					else {
						System.out.println("Student not addedd");
					}
					break;
					
				case 2:
					List<Student> allStudents = studentDAO.getAllStudents();
					System.out.println("**********************************");
					System.out.println("       List of All Student        ");
					System.out.println("**********************************");
					for(Student s : allStudents) {
						System.out.println("Id         : "+s.getId());
						System.out.println("Name       : "+s.getName());
						System.out.println("Roll no    : "+s.getRollno());
						System.out.println("Department : "+s.getDepartment());
						System.out.println("Email      : "+s.getEmail());
						System.out.println("Phone      : "+s.getPhone());
						System.out.println("Marks      : "+s.getMarks());
						System.out.println("-----------------------------------");
					}
					break;
					
				case 3:
					Student student1 = new Student();
					
					System.out.println("Enter Student Id : ");
					student1.setId(scanner.nextInt());
					
					System.out.println("Enter Student name : ");
					student1.setName(scanner.next());
					
					scanner.next();
					
					System.out.println("Enter Student roll no : ");
					student1.setRollno(scanner.nextInt());
					
					System.out.println("Enter Student department : ");
					student1.setDepartment(scanner.next());
					
					System.out.println("Enter Student email : ");
					student1.setEmail(scanner.next());
					
					System.out.println("Enter Student phone :  ");
					student1.setPhone(scanner.next());
					
					System.out.println("Enter Student marks : ");
					student1.setMarks(scanner.nextDouble());
					
					boolean updateStudent = studentDAO.updateStudent(student1);
					if(updateStudent == true) {
						System.out.println("Student updated successfully : ");
					}
					else {
						System.out.println("Student not updated");
					}
					break;
					
				case 4:
					System.out.println("Enter student id : ");
					int id = scanner.nextInt();
					boolean delete = studentDAO.deleteStudent(id);
					if(delete == true) {
						System.out.println("Student deleted successfully");
					}
					else {
						System.out.println("Student not deleted");
					}
					break;
					
				case 5:
					System.out.println("Total Student is "+studentDAO.totalStudent());
					break;
					
				case 6:
					System.out.println("Highest mark : "+studentDAO.highestMark());
					break;
					
				case 7:
					System.out.println("Lowest mark : "+studentDAO.lowestMark());
					break;
					
				case 8:
					studentDAO.departmentStudent();
					break;
					
				case 9:
					studentDAO.studentCSVFile();
					break;
					
				case 10:
					studentDAO.markWiseStudent();
					break;
					
				case 11:
					System.out.println("Enter a roll no.");
					int rollNo = scanner.nextInt();
					Student studentByRollNo = studentDAO.getStudentByRollNo(rollNo);
					if(studentByRollNo != null) {
						System.out.println("Id : "+studentByRollNo.getId());
						System.out.println("Name : "+studentByRollNo.getName());
						System.out.println("RollNo : "+studentByRollNo.getRollno());
						System.out.println("Department : "+studentByRollNo.getDepartment());
						System.out.println("Email : "+studentByRollNo.getEmail());
						System.out.println("Phone : "+studentByRollNo.getPhone());
						System.out.println("Marks : "+studentByRollNo.getMarks());
					}
					else {
						System.out.println("Roll no not found.");
					}
					break;
					
				case 12:
					System.out.println("Enter a name.");
					String name = scanner.next();
					Student studentByName = studentDAO.getStudentByName(name);
					if(studentByName != null) {
						System.out.println("Id : "+studentByName.getId());
						System.out.println("Name : "+studentByName.getName());
						System.out.println("RollNo : "+studentByName.getRollno());
						System.out.println("Department : "+studentByName.getDepartment());
						System.out.println("Email : "+studentByName.getEmail());
						System.out.println("Phone : "+studentByName.getPhone());
						System.out.println("Marks : "+studentByName.getMarks());
					}
					else {
						System.out.println("Name not found.");
					}
					break;
					
				case 13:
					System.out.println("Enter a department.");
					String department = scanner.next();
					Student studentByDepartment = studentDAO.getStudentByDepartment(department);
					if(studentByDepartment != null) {
						System.out.println("Id : "+studentByDepartment.getId());
						System.out.println("Name : "+studentByDepartment.getName());
						System.out.println("RollNo : "+studentByDepartment.getRollno());
						System.out.println("Department : "+studentByDepartment.getDepartment());
						System.out.println("Email : "+studentByDepartment.getEmail());
						System.out.println("Phone : "+studentByDepartment.getPhone());
						System.out.println("Marks : "+studentByDepartment.getMarks());
					}
					else {
						System.out.println("Department not found.");
					}
					break;
				case 14:
					System.out.println("Enter min marks.");
					Double minMarks = scanner.nextDouble();
					
					System.out.println("Enter max marks.");
					Double maxMarks = scanner.nextDouble();
					
					studentDAO.searchStudentByMarksRange(minMarks,maxMarks);
					break;
				default:
					System.out.println("Invalid choice");
				}
				System.out.println("Do you want to repeat the operation? (yes/no)");
	            String response = scanner.next().toLowerCase();
	            repeat = response.equals("yes");
			}
			System.out.println("Thanks......");
		}
		else {
			System.out.println("Error credentials || Invalid login");
		}
		
		scanner.close();
	}
}
