package smartstudent;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		System.out.println("*******************************************");
		System.out.println("**                SMS                    **");
		System.out.println("*******************************************");
		
		
		System.out.println("What Do You Want GUI or Console.");
		System.out.println("For GUI press 1.");
		System.out.println("For Console press 2.");
		
		Scanner scanner = new Scanner(System.in);
		int choice = scanner.nextInt();
		switch(choice) {
		case 1:
			new UI();
			break;
		case 2:
			AdminServices services = new AdminServices();
			services.consoleApp();
			break;
		default:
			System.out.println("Invalid choice");		
		}
		scanner.close();
	}
}
