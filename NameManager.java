package lab7;

import java.util.ArrayList ;
import java.util.Iterator ;
import java.util.List;

public class  NameManager {
	
	private List<String> names =  new ArrayList<String>();
	
	public void addName(String name) { 
		names.add(name);
	}
	
	public void removeLongNames() {
		Iterator<String> iterator = names.iterator();

        while (iterator.hasNext()) {
            String current = iterator.next();
            // Remove safely via Iterator when length exceeds 15 characters
            if (current != null && current.length() > 15) {
                iterator.remove();
            }
		
	}
	
}
}	