package StringsProgram;

import java.util.HashSet;

public class FindOwelandConsonent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="Vandita";
		int owels=0;
		int consonent=0;
		String s1="";
		String s2="";
		for(int i=s.length()-1;i>=0;i--)
		{
			char c=s.charAt(i);
			System.out.print(c);
			if (c=='a'||c=='e' ||c=='i'||c=='o'||c=='u')
			{
				owels=owels+1;
				s1=s1+c;
				
			}
			else 
			{
				consonent+=1;
				s2=s2+c;
			}
			
		}
		System.out.println();
		System.out.println("Total owels count is " + owels + " owels are "+ "'" + s1+ "'");
		System.out.println("Total consonent count is " + consonent+ " consonents are "+ "'" + s2+ "'");
	
	}

}
