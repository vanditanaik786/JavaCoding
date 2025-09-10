package StringsProgram;

import java.util.HashSet;
import java.util.Set;

public class DuplicateChar_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="475879vanditap76876ramodnaik";
	       char c[]=s.toCharArray();
	       Set<Character>set=new HashSet<>();
	       Set<Character>duplicates=new HashSet<>();
	       for(char ch:c)
	       {
	           if(set.add(ch)==false)
	           {
	              duplicates.add(ch);
	            
	           }
	               
	       }    
//	       System.out.println(duplicates);
	               for(char chr:duplicates)
	               {
	            	   
	                   System.out.print(chr);
	               }
	          
	       
	    
	}

}
