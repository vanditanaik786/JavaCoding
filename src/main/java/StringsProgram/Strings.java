package StringsProgram;

import java.util.Arrays;

public class Strings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		
// Length 
		//1st method
//		String s1="Vandita";
//	     int i=s1.length();
//		System.out.println(i);
		
		// Length 2nd method
//		System.out.println("pramod".length());
		
/* Concat
		String s1="vandita";
		String s2= " Pramod";
		String s3= " Naik";
	System.out.println(s1.concat(s2).concat(s3));
	// Using + operator
	System.out.println(s1+s2+s3);
	System.out.println(s1.concat(s2+s3));
	System.out.println("vandita" + " Pramod" +" Naik"); 
	System.out.println("vandita"+" " +"Pramod"+ " "+"Naik"); */

/* //trim - Remove the spaces
		
		String s1="  vandita naik             ";
		System.out.println(s1.length());//Before trim Length
		String S=s1.trim();
		System.out.println(S);
		System.out.println(S.length());//After trim length */
		
/* // char At
		String s="vandita";
		System.out.println(s.charAt(4));//4 is index no. */
		
		
 /* // Contains- Returns boolean value
		String s1="welcome vandita naik";
		String s2="naik";
		boolean b= s1.contains(s2);
		System.out.println(b); */
		
/* // equals and equalignore case
		String s1="vandita";
		String s2= "vanditA";
		String s3 ="VanditA";
		System.out.println(s1.equals(s2));
		System.out.println(s1.equalsIgnoreCase(s3)); */
		
/* //replace 
		String s1= " welcome to java selenium and python selenium and C# selenium";
		String s= s1.replace('e','x');//single char replacing.
		System.out.println(s);
		String s2= s1.replace("selenium", "Automation");
		System.out.println(s2); */
		
/* //substring
	String	s= "vanditanaik";
	System.out.println(s.substring(0, 5));// always take end index+1 for end index */
		
	/* //toupper case , to lowercase
		String s="VanDitA";
		String s1=s.toLowerCase();
		String s2=s.toUpperCase();
		System.out.println(s1);
		System.out.println("UpperCase: " + s2); */
		
/*//spit- always returns an array
		String s="vanditanaik11@gmail.com";
		String a[]=s.split("@");
	    System.out.println(a[0]); //vanditanaik11
	    System.out.println(a[1]); //gmail.com
		System.out.println(Arrays.toString(a));// [vanditanaik11, gmail.com]converting from string to array */
		
		
/* //Removing $ and comma from the no.s
		String s= "$12,34,56";
		String s1=s.replace("$", "").replace(",", "");
		System.out.println(s1);*/
		
/* //Ex:2 o/p: 3 arrays [abc, 123, xyz]
		String s= "abc,123@xyz";
		String a[]=s.split("@");
		System.out.println(a[0]);
		System.out.println(a[1]);
		String a1[]=a[0].split(",");
		System.out.println(a1[0]);
		System.out.println(a1[1]);		
		System.out.println(a1[0].toString());
		System.out.println(a1[1].toString());
		System.out.println(a[1].toString()); */
		
//2nd method
		String s= "abc,123@xyz";
		String a[]=s.split(",");
		System.out.println(Arrays.toString(a));//[abc, 123@xyz]
		String a1[]=a[1].split("@");
		System.out.println(Arrays.toString(a1));//[123, xyz]
		System.out.println(a[0]);
		System.out.println(a1[0]);
		System.out.println(a1[1]);
		
		System.out.print(a[0]+a1[0]+a1[1]);

	}

}
