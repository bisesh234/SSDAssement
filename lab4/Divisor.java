package lab4;
import java.util.Scanner;
public class Divisor {
	public static void main(String[] args) {
		
        Scanner scanner = new Scanner(System.in);
        int result;
        int total = 10;
       
        System.out.println("enter the dividsor");
        
        
        try {
        	String divisor = scanner.nextLine();
        	result = total/Integer.parseInt(divisor);
        	System.out.println("result = " + result);
        	
        }
        catch(ArithmeticException e){
        	System.out.println("Thne entered number was  0");
        }
        catch(NumberFormatException e) {	
        	System.out.println("Thne entered value must me number");
        }
        	scanner.close();
        
        }
}
        
        
        


