
package ArrayPrograms;

import java.util.HashSet;
import java.util.Set;

public class abcabcbb_abc_3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="abcabcbb";
		char c[]=s.toCharArray();
		Set<Character>set=new HashSet<Character>();
		for(char ch:c)
		{
			set.add(ch);
		}
		for(char chr:set)
		{
			System.out.println(chr);
		}
	
		System.out.println(set.size());
	}

}
