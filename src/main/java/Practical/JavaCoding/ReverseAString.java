
package Practical.JavaCoding;

public class ReverseAString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
/*		//Verticle
		String s="SELENIUM";
		System.out.println("Length  :" + s.length());
		
		for(int i=s.length()-1;i>=0;i--)
		{
			char s1=s.charAt(i); //charAt() method is a method of the String class that returns the character at a specified index in a string.
		
			System.out.println(s1);	
		} */
	
	// Horizontal		
/*		String s="SELENIUM";
		System.out.println("Length  :" + s.length());
		String rev="";
		for(int i=s.length()-1;i>=0;i--)
		{
			char s1=s.charAt(i); //charAt() method is a method of the String class that returns the character at a specified index in a string.
			rev=rev+ s1;
				
		}
		System.out.println(rev); */
		
// Using StringBufferClass
		String s1="SELENIUM";
		StringBuffer sf1= new StringBuffer(s1); // Default constructor
		System.out.println(sf1.reverse());
		
		StringBuffer sf2= new StringBuffer("VANDITA"); //Constructor with Initial String
		System.out.println(sf2.reverse());
		
		
	}

}