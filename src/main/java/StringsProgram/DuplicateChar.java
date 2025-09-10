package StringsProgram;

import java.util.HashSet;
import java.util.Set;

public class DuplicateChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="welcometojava";
		char c[]=s.toCharArray();
		
		
		Set<Character> st= new HashSet<Character> ();
		for(char ch:c)
		{
			if (st.add(ch)==false)
			{
				
				System.out.print(ch + " ");
				
			}
		}
		
		
	}

}
