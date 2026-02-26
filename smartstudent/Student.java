package smartstudent;

public class Student {
	private int id;
	private String name;
	private int rollno;
	private String department;
	private String email;
	private String phone;
	private double marks;
	public Student() {
		super();
	}
	public Student(int id, String name, int rollno, String department, String email, String phone, double marks) {
		super();
		this.id = id;
		this.name = name;
		this.rollno = rollno;
		this.department = department;
		this.email = email;
		this.phone = phone;
		this.marks = marks;
	}
	public Student(String name, int rollno, String department, String email, String phone, double marks) {
		super();
		this.name = name;
		this.rollno = rollno;
		this.department = department;
		this.email = email;
		this.phone = phone;
		this.marks = marks;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getRollno() {
		return rollno;
	}
	public void setRollno(int rollno) {
		this.rollno = rollno;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public double getMarks() {
		return marks;
	}
	public void setMarks(double marks) {
		this.marks = marks;
	}
	
}
