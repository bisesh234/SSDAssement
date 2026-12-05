package lab4task;

public class ArrayProccessor {
	int getArrayLength(Object [] a) {
		int count  =  0 ;
		
		try {
            while (true) {
                Object t = a[count];
                count++;
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            // Loop terminates naturally once count reaches the array's length
        }

        return count;
    }

}
