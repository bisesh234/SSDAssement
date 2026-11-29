package lab4task;

/**
 * Driver class to test ArrayProcessor and Menu exception handling.
 */
public class Driver {

    /**
     * Main entry point executing tests for both lab tasks.     */
    public static void main(String[] args) {
        // --- Task 1: ArrayProcessor ---
        ArrayProccessor ap = new ArrayProccessor();
        int len = ap.getArrayLength(new String[] {"one", "two", "three"});
        System.out.println("Array length is " + len);

        System.out.println("-----------------------------");

        // --- Task 2: Menu and InvalidOptionException ---
        Menu menu = new Menu();
        int[] testOptions = {1, 2, 3, 0, 5, -1};

        for (int opt : testOptions) {
            try {
                menu.displayMenuOption(opt);
            } catch (InvalidOptionException e) {
                // Report the problem using the custom exception message
                System.err.println("Error: " + e.getMessage());
            }
        }
    }
}