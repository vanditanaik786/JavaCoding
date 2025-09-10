package StringsProgram;

public class FirstLetterReverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="vandita";
		String rev="";
		for(int i=s.length()-1;i>=0;i--)
		{
			char c=s.charAt(i);
			rev=rev+c;
		}
		String st=rev.substring(0,1).toUpperCase()+rev.substring(1);
		System.out.println(st);
		
	}

}
