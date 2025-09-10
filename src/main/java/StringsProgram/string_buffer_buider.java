package StringsProgram;

public class string_buffer_buider {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
// Reverse function is not available in String class , but it is available in String Builder and Buffer class.
		String s="welcome";
		StringBuffer sb1= new StringBuffer(s);
		System.out.println(sb1.reverse());
		
		
		
		StringBuilder s1= new StringBuilder("welcome");
		System.out.println(s1.reverse());
	}

}
