
package StringsProgram;

public class SplittingString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String email="vandita.naik@gmail.com!pramod.naik&vandita";
		String  parts[]=email.split("[@.!&]");
		for(String s:parts)
		{
			System.out.println(s);
		}
		
		

		
	}

}
