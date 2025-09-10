package StringsProgram;

public class String_abc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="abcde";
		String s1="";

		for(int i=0;i<s.length();i++)
		{
			char c=s.charAt(i);
			for(int j=0; j<=i;j++)
			{
				s1=s1+c;
			}
			
		}
		System.out.println(s1);	
		
	}

}
