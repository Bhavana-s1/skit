package skitapp;
import java.util.Scanner;
public class Main {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter First Name: ");
        String firstName = sc.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = sc.nextLine();

        Employee emp = new Employee(firstName, lastName);

        System.out.println("Please enter the department from the following:");
        System.out.println("1. Technical");
        System.out.println("2. Admin");
        System.out.println("3. Human Resource");
        System.out.println("4. Legal");

        int choice = sc.nextInt();
        String dept = "";

        switch(choice) {
            case 1: dept = "tech"; break;
            case 2: dept = "admin"; break;
            case 3: dept = "hr"; break;
            case 4: dept = "legal"; break;
            default: dept = "general";
        }

        emp.setDepartment(dept);

        CredentialService cs = new CredentialService();
        String email = cs.generateEmailAddress(emp);
        String password = cs.generatePassword(8);

        emp.setEmail(email);
        emp.setPassword(password);

        cs.showCredentials(emp);

        sc.close();

	}

}
