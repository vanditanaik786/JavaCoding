
package Practical.JavaCoding;

public class swapString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//Without using third variable		
		String s1= "Hello";
		String s2= "World";
		
		//Concat 2 strings
		s1= s1+s2;
		System.out.println(s1);
		
		s2=s1.substring(0, s1.length()-s2.length());
		System.out.println(s2);
		s1= s1.substring(s2.length());
		System.out.println(s1);
		
		//Substring works like this
		System.out.println(s1.substring(0,2));

		
// Using 3rd variable		
//		String a="vp";
//		String b="pv";
//		String c="";
//		c=a;
//		a=b;
//		b=c;
//		System.out.println(a);
//		System.out.println(b);
		
		
	}

}
