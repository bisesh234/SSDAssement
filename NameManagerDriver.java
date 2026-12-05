package lab7;

public class NameManagerDriver {

	public static void main(String[] args) {
		NameManager manager = new NameManager();
		
		manager.addName("leson");
        manager.addName("iggs");
        manager.addName("mith");
        manager.addName("hig");
        manager.addName("son");

        System.out.println("All names:" + (manager));
        

        manager.removeLongNames();

        System.out.println("\nNames after removing entries longer than 15 characters:" + (manager));
	

	}

}
