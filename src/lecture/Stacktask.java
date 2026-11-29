package lecture;
import java.util.Stack;

public class Stacktask {
	public static void main(String[] args) {
		Stack<Integer> values = new Stack<Integer>() ;
		
		
		values.push(10);
		values.push(20);
		values.push(50);
	int	tos = values.pop();
		System.out.println("Value at the top of the stack is \t" + values.peek());
	}

}
