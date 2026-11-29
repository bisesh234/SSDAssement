package lab4;
import java.util.Scanner;

public class Password {
	int gen_hash(String pwd) throws InvalidPWException {
		if (pwd.length() < 5 || pwd.length() >32)
			throw new InvalidPWException();
		return 1;//pwd.hash();
		
	}
	public static void main(String[] args) throws InvalidPWException {
		Scanner scanner = new Scanner(System.in);
		  
		try {
			String password =  scanner.nextLine ();
			int hashVal = gen_hash(password);
			System.out.println("Hash of password is" + hex(hashVal));
			
		}
		catch (InvalidPWExcepation e) {
			System.out.println("Password does not  conforom to requirement")
		}
		scanner.close();
        
	}

}
