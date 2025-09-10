package StringsProgram;

public class Reverse2ndword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="Vandita Pramod Naik";
		String words[]=s.split(" ");
		String middleword=words[words.length-2];
		StringBuilder s1= new StringBuilder(middleword);
		String s2=s1.reverse().toString();
		words[words.length-2]=s2;
		String output=String.join(" ", words);
		System.out.println(output);
	}

}
