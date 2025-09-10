package StringsProgram;

public class swappingStrings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s1="selenium";
		String s2="java";
		 s1=s1+s2; //seleniumjava
	 s2=s1.substring(0,s1.length()-s2.length());//(0,8)i.e selenium.
		
		s1=s1.substring(s2.length());//s2 became selenium and It means s1.substring(8(0 included, last index excludedmeans 7th)= starts from 8th index, 
		System.out.println(s1);
		System.out.println(s2);
		
	}

}
