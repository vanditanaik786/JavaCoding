package StringsProgram;

public class SubstringExistsinaString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="vanditapramodnaik";
		String text="pramodu";
		
		if(s.indexOf(text)!=-1)
		{
			System.out.println(text + " is present in the string");
		}
		else
		{
			System.out.println(text + " is not present in the string");
		}
	}

}
