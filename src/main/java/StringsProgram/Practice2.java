package StringsProgram;

import java.util.HashMap;
import java.util.Map;

public class Practice2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="VaNdiTa";
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
		if(Character.isUpperCase(ch))
		{
			ch=Character.toLowerCase(ch);
		}
		else 
		{
			ch=Character.toUpperCase(ch);
		}
		System.out.print(ch);
		}
		
	}

}
