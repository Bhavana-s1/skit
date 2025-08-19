package skitapp;
import java.util.Random;
public class CredentialService {
	public String generateEmailAddress(Employee emp) {
        return emp.getFirstName().toLowerCase() + emp.getLastName().toLowerCase() +
               "@" + emp.getDepartment() + ".skit.ac.in";
    }

    public String generatePassword(int length) {
        String capitalLetters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String smallLetters = "abcdefghijklmnopqrstuvwxyz";
        String numbers = "0123456789";
        String specialChars = "!@#$%^&*()_+";

        String combinedChars = capitalLetters + smallLetters + numbers + specialChars;
        Random random = new Random();
        char[] password = new char[length];

        password[0] = capitalLetters.charAt(random.nextInt(capitalLetters.length()));
        password[1] = smallLetters.charAt(random.nextInt(smallLetters.length()));
        password[2] = numbers.charAt(random.nextInt(numbers.length()));
        password[3] = specialChars.charAt(random.nextInt(specialChars.length()));

        for (int i = 4; i < length; i++) {
            password[i] = combinedChars.charAt(random.nextInt(combinedChars.length()));
        }

        return new String(password);
    }

    public void showCredentials(Employee emp) {
        System.out.println("Dear " + emp.getFirstName() + ", your generated credentials are as follows:");
        System.out.println("Email ---> " + emp.getEmail());
        System.out.println("Password ---> " + emp.getPassword());
    }
}
