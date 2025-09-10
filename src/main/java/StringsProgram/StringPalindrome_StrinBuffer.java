package StringsProgram;

public class StringPalindrome_StrinBuffer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str="maM";
		StringBuffer sb=new StringBuffer(str);
		String rev=sb.reverse().toString();
//		System.out.println(rev);
		if(str.equalsIgnoreCase(rev))
		{
			System.out.println("Given string is Palindrome");
		}
		else
		{
			System.out.println("Given string is not Palindrome");
		}
	}

}
