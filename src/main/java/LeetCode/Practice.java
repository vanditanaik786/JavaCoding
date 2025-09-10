package LeetCode;

import java.util.HashMap;
import java.util.Map;

public class Practice {
	
	
public static void main(String[] args) {
		// TODO Auto-generated method stub

	String s = "a4b3c4";//aaaabbbcccc
	String st="";
	for(int i=0;i<s.length();i=i+2)
	{
		char c=s.charAt(i);
		char num=s.charAt(i+1);
		int count=Character.getNumericValue(num);
		for(int j=0;j<count;j++)
		{
			st=st+c;
		}
		
	}
	System.out.println(st);
	
	
	
	
	

			
			
					
				

			
		
}
}
		
	
		
		
		
	


