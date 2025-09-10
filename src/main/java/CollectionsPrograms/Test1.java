package CollectionsPrograms;

import java.util.HashMap;
import java.util.Map.Entry;

public class Test1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 HashMap<Integer, String> map = new HashMap<>();
	        
	        // Add key-value pairs
	        map.put(106, "Apple");
	        map.put(104, "Banana");
	        map.put(103, "Orange");
	        map.put(101, "Grapes");
	        map.put(102, "Mango"); // Null key allowed
	        map.put(105, "Plum");
	        
	        for(Entry<Integer, String>m:map.entrySet())
	        {
	        	System.out.println(m.getKey()+" : "+m.getValue());
	        }
	}

}
