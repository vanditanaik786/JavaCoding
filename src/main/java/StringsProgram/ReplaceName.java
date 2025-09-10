package StringsProgram;

public class ReplaceName {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//Transform 'My name is so and so' → '{My-name-is-so-and-so}'
		String s="My name is so and so";
		String transform=s.replace(" ", "-");
	
		transform="{"+transform+"}";
		System.out.println(transform);
	}

}
