package StringsProgram;

public class equals_and_doubleequal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//== compares the object
// equals compares the value of an object
// if we use new keyword we should use equals 
// if we assign the value to string directly then we can use ==
		
		
/*		String s1= "abc";
		String s2= "abc";
		System.out.println(s1==s2); //true
		System.out.println(s1.equals(s2));//true 
		
//2nd scenario		
		String s1= new String ("abc");
		String s2= new String ("abc");
		System.out.println(s1==s2); //false
		System.out.println(s1.equals(s2));// True */
		
//3rd scenario		
				String s1= "abc";
				String s2= new String ("abc");
				System.out.println(s1==s2); //false
				System.out.println(s1.equals(s2));// True	
		
	}

}
