package StringsProgram;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//Using String buffer		
		String str= "Vandita";
		StringBuffer sb= new StringBuffer(str);
		sb.reverse();
		System.out.println("after reverse  "+ sb);
		
		StringBuffer sb2= new StringBuffer("pramod");
		sb2.reverse();
		System.out.println("after reverse  "+ sb2);
		
//Without using StringBuffer
		String str1="welcome to vandita's home";
		System.out.println(str1.length());
		for(int i=str1.length()-1;i>=0;i--)
		{
		char c=str1.charAt(i);
			System.out.print(c);
		}
		
		
	}

}
