package loopsStatements;

public class Login_Attempts {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int attempts = 1;
		
		while(attempts <= 3) {
			System.out.println("Attempt"+attempts + ":Trying to login ...");
			attempts++;
		}
		System.out.println("Account locked!");

	}

}
