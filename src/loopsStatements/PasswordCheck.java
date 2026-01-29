package loopsStatements;
import java.util.Scanner;

public class PasswordCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String password = "";		
		while(!password.equals("admin123")){
			System.out.println("Enter password: ");
			password = sc.nextLine();
		}
		System.out.print("Access Granted!");
		sc.close();
	}
}
