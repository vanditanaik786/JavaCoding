package StringsProgram;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class noOfOccurance_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="vandita pramod keeku peeku keeku pramod pramod keeku";
		String words[]=s.split(" ");
		Map<String, Integer> m=new HashMap<>();
		for(String wrds:words)
		{
		m.put(wrds, m.getOrDefault(wrds, 0)+1);	
		}
		for(Entry<String, Integer>entry:m.entrySet())
          {
        	System.out.println(entry.getKey() + " Appaears "+ entry.getValue()+" times ");  
          }
		
	}

}
