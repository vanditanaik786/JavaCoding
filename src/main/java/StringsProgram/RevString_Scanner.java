package StringsProgram;

import java.util.Scanner;

public class RevString_Scanner {
	public static void revString(String s1)
	{
		for( int i=s1.length()-1; i>=0;i--)
		{
			char c=s1.charAt(i);
			System.out.print(c);
		}
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a string ");
		String str=sc.nextLine();
		revString(str);
	}

}
