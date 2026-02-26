package smartstudent;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class UI extends JFrame{
	private static final long serialVersionUID = 1L;
	JTextField txtUsername;
	JPasswordField txtPassword;
	JButton btnLogin;	
	
	public UI() {
		setTitle("Smart Student");
		setSize(300,200);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JPanel panel = new JPanel(new GridLayout(3,2,10,10));
		panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
		
		panel.add(new JLabel("Username : "));
		txtUsername = new JTextField();
		panel.add(txtUsername);
		
		panel.add(new JLabel("Password : "));
		txtPassword = new JPasswordField();
		panel.add(txtPassword);
		
		btnLogin = new JButton("Login");
		panel.add(new JLabel());
		panel.add(btnLogin);
		
		add(panel);
		
		btnLogin.addActionListener(e -> login());
		setVisible(true);
	}
	private void login() {
		String username = txtUsername.getText();
		String password = new String(txtPassword.getPassword());
		AdminServices adminServices = new AdminServices();
		if(adminServices.loginAdmin(username, password) == true) {
			JOptionPane.showMessageDialog(this, "Admin Login Successfully.");
			dispose();
			new Dashboard();
		}
		else {
			JOptionPane.showMessageDialog(this, "Invalid Username or password ","Error",JOptionPane.ERROR_MESSAGE);
		}
	}
}


class Dashboard extends JFrame{
	private static final long serialVersionUID = 1L;
	static String storeValue;
	
	public Dashboard() {
		setTitle("Admin Dashboard");
		setSize(1200,600);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new FlowLayout());
		
		//Heading
		setLayout(new BorderLayout());
		JLabel titleLable = new JLabel(
				"<html><u> -- SMART STUDENT-- </html></u>"
				,JLabel.CENTER);
		
		//Student add
		JButton addStudentBtn = new JButton("Add Student");		
		addStudentBtn.addActionListener(e -> new StudentForm());
		
		//Add Button
		JPanel centerPanel = new JPanel();
		centerPanel.add(addStudentBtn);
		
		//Table
		StudentDAO dao = new StudentDAO();
		List<Student> students = dao.getAllStudents();
		DefaultTableModel model = new DefaultTableModel();
		model.addColumn("id");
		model.addColumn("Name");
		model.addColumn("RollNo");
		model.addColumn("Department");
		model.addColumn("Email");
		model.addColumn("Phone");
		model.addColumn("Marks");
				
		for(Student s : students) {
			model.addRow(new Object[] {
					s.getId(),
					s.getName(),
					s.getRollno(),
					s.getDepartment(),
					s.getEmail(),
					s.getPhone(),
					s.getMarks(),
			});
		}
		JTable table = new JTable(model);
		
		//Delete
		JLabel label = new JLabel("Enter id");
		JTextField textField = new JTextField(15);
		JButton inputButton = new JButton("Delete");
		inputButton.addActionListener(e->{
			storeValue = textField.getText();
			System.out.println(storeValue);
			int value = Integer.parseInt(storeValue);
			boolean delete = dao.deleteStudent(value);
			if(delete == true) {
				System.out.println("Student deleted successfully");
			}
			else {
				System.out.println("Student not deleted");
			}

		});		
		JPanel deletePanel = new JPanel();
		deletePanel.add(label);
		deletePanel.add(textField);
		deletePanel.add(inputButton);
		
		//Student update
		JButton updateStudentBtn = new JButton("Update Student");		
		updateStudentBtn.addActionListener(e -> new StudentUpdateForm());
		JPanel updatePanel = new JPanel();
		updatePanel.add(updateStudentBtn);
	
		
		//calling 
		add(titleLable,BorderLayout.PAGE_START);
		add(centerPanel,BorderLayout.WEST);
		add(updatePanel,BorderLayout.EAST);
		add(new JScrollPane(table),BorderLayout.PAGE_END);
		add(deletePanel);
		setVisible(true);
	}
}
class StudentForm extends JFrame{
	private static final long serialVersionUID = 1L;
	JTextField txtName , txtRollNo , txtDepartment , txtEmail , txtPhone , txtMarks;
	String name;
	int rollno;
	String department;
	String email;
	String phone;
	double marks;
	
	public StudentForm() {
		setTitle("Add Student");
		setSize(350,200);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		
		JPanel panel = new JPanel(new GridLayout(4,2,10,10));
		panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
		
		panel.add(new JLabel("Name "));
		txtName = new JTextField();
		panel.add(txtName);
		
		panel.add(new JLabel("RollNo "));
		txtRollNo = new JTextField();
		panel.add(txtRollNo);
		
		panel.add(new JLabel("Department "));
		txtDepartment = new JTextField();
		panel.add(txtDepartment);
		
		panel.add(new JLabel("Email "));
		txtEmail = new JTextField();
		panel.add(txtEmail);
		
		panel.add(new JLabel("Phone No "));
		txtPhone = new JTextField();
		panel.add(txtPhone);
		
		panel.add(new JLabel("Marks "));
		txtMarks = new JTextField();
		panel.add(txtMarks);
		
		JButton btnSave = new JButton("Save");
		panel.add(new JLabel());
		panel.add(btnSave);
		
		btnSave.addActionListener(e -> saveStudent());
		add(panel);
		setVisible(true);
	}
	
	private void saveStudent() {
		name = txtName.getText();
		rollno = Integer.parseInt(txtRollNo.getText());
		department = txtDepartment.getText();
		email = txtEmail.getText();
		phone = txtPhone.getText();
		marks = Double.parseDouble(txtMarks.getText());
		
		Student student = new Student(name,rollno,department,email,phone,marks);
		
		StudentDAO studentDAO = new StudentDAO();
		studentDAO.addStudent(student);
		
		
		JOptionPane.showMessageDialog(this, 
				"Student saved.\n\n"+
		"name : " + name +
		"\nRollNo : " + rollno +
		"\ndepartment : " + department + 
		"\nemail : " + email + 
		"\nphone : " + phone +
		"\nmarks : " + marks
				);
		
		dispose();
	}
}
class StudentUpdateForm extends JFrame{
	private static final long serialVersionUID = 1L;
	JTextField txtId , txtName , txtRollNo , txtDepartment , txtEmail , txtPhone , txtMarks;
	int id;
	String name;
	int rollno;
	String department;
	String email;
	String phone;
	double marks;
	
	public StudentUpdateForm() {
		setTitle("Update Student");
		setSize(350,200);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		
		JPanel panel = new JPanel(new GridLayout(4,2,10,10));
		panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
		
		panel.add(new JLabel("Id "));
		txtId = new JTextField();
		panel.add(txtId);
		
		panel.add(new JLabel("Name "));
		txtName = new JTextField();
		panel.add(txtName);
		
		panel.add(new JLabel("RollNo "));
		txtRollNo = new JTextField();
		panel.add(txtRollNo);
		
		panel.add(new JLabel("Department "));
		txtDepartment = new JTextField();
		panel.add(txtDepartment);
		
		panel.add(new JLabel("Email "));
		txtEmail = new JTextField();
		panel.add(txtEmail);
		
		panel.add(new JLabel("Phone No "));
		txtPhone = new JTextField();
		panel.add(txtPhone);
		
		panel.add(new JLabel("Marks "));
		txtMarks = new JTextField();
		panel.add(txtMarks);
		
		JButton btnSave = new JButton("Update");
		panel.add(new JLabel());
		panel.add(btnSave);
		
		btnSave.addActionListener(e -> saveStudent());
		add(panel);
		setVisible(true);
	}
	private void saveStudent() {
		id = Integer.parseInt(txtId.getText());
		name = txtName.getText();
		rollno = Integer.parseInt(txtRollNo.getText());
		department = txtDepartment.getText();
		email = txtEmail.getText();
		phone = txtPhone.getText();
		marks = Double.parseDouble(txtMarks.getText());
		
		Student student = new Student(id,name,rollno,department,email,phone,marks);
		
		StudentDAO studentDAO = new StudentDAO();
		boolean update = studentDAO.updateStudent(student);
		if(update == true) {
			System.out.println("Student updated");
		}
		else {
			System.out.println("Student not updated");
		}
		
		
		JOptionPane.showMessageDialog(this, 
				"Student saved.\n\n"+
		"name : " + name +
		"\nRollNo : " + rollno +
		"\ndepartment : " + department + 
		"\nemail : " + email + 
		"\nphone : " + phone +
		"\nmarks : " + marks
				);
		
		dispose();
	}
}

