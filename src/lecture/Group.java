package lecture;

import java.util.ArrayList;
import java.util.List;

public class Group {

	public static void main(String[] args) {
		List<String> names = new ArrayList<String>();

		names.add("Supran");
		names.add("KC ");
		names.add("Khaka");
		names.add("Bizon ");

		System.out.println("name of group  \n");
		System.out.println(names);

		for (String name : names) {
			System.out.println("next name in the list is: " + name);
		}
	}

}