package StringsProgram;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class countNoOfoccurance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="vanditapramodnaik";
		String s1="";
		Map<Character,Integer> m=new HashMap<>();
		for(int i=0; i<s.length();i++)
		{
		char c=s.charAt(i);
			m.put(c, m.getOrDefault(c, 0)+1);
		}
		
		for(Entry<Character,Integer> entry: m.entrySet())
		{
			System.out.println(entry.getKey()+" appaers "+ entry.getValue()+" times");
		}
		
	}

}
