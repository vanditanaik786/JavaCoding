package StringsProgram;

import java.util.HashSet;
import java.util.Set;

public class DuplicateElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s[]= {"Java","Python","Ruby","JS", "Python","Ruby"};
		Set<String> store= new HashSet<String> ();
		Set<String> duplicates= new HashSet<String> ();
		for(String name:s)
		{
			if(store.add(name)==false)
			{
				duplicates.add(name);
				
			}
		}
		for(String st:duplicates)
		{
			System.out.println(st);
		}
		
	}

}
