
package Practical.JavaCoding;

import java.util.ArrayList;
import java.util.List;

public class CountCAPS {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="VanditApRamoD";
		int count=0;
		List<Character>lst=new ArrayList<>();
		for(int i=0;i<s.length();i++)
		{
			char c=s.charAt(i);
			if(Character.isUpperCase(c))
			{
			count=count+1;
			lst.add(c);
			
			}
		}
		System.out.println(count);
		for(char ch:lst)
		{
			System.out.print(ch);
		}
		System.out.print(lst);
	}

}
