package lab4task;

public class Menu {
	public void displayMenuOption(int opt) throws InvalidOptionException {
        if (opt < 1 || opt > 3) {
            throw new InvalidOptionException("Invalid option: " + opt + ". Please select an option between 1 and 3.");
        }

        System.out.println("Menu option " + opt + " selected");
    }

}
