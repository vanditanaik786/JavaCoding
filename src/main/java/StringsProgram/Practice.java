package StringsProgram;

import java.util.HashSet;
import java.util.Set;

public class Practice {	
public static void main(String[] args) {
	
	String s = "VaNdiTA";
	for(int i=0;i<s.length();i++)
	{
		char c=s.charAt(i);
		if(Character.isUpperCase(c))
		{
			c=Character.toLowerCase(c);
		}
		else if(Character.isLowerCase(c))
		{
			c=Character.toUpperCase(c);
			
		}
		System.out.print(c);
	}
	

}
}


	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	


	
		
		
			
			
			
		
	
	
	






