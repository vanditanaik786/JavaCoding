
package StringsProgram;

public class StringToAscii {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="vandita";
		
		for( int i=0; i<s.length();i++)
		{
			char c= s.charAt(i);
			int ascii=(int)c;
			System.out.println(" Ascii value of " +c+" is "+ ascii);
		}
		
	}

}
