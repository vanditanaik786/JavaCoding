
package StringsProgram;

public class RemoveSpecialChars {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
	//Regular expressions 	[^a-zA-Z0-9]
		
		String s="#$%^&^^Welcome to selenium Java&*&(*(*)";
		
		System.out.println(s.replaceAll("[^a-zA-Z0-9]", ""));
	}


}
