/**
 * 
 */
package ArrayPrograms;

import java.util.Scanner;

/**
 * 
 */
public class scanner {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
/* // int

		Scanner sc = new Scanner (System.in);
		System.out.println("Enter a number :" );
		int num= sc.nextInt();
		System.out.println("Given number is :" + num );
		
// Double
		Scanner sc= new Scanner (System.in);
		System.out.println("Enter a number :" );
		double num= sc.nextDouble();
		System.out.println("Given number is :" + num );
		
//String
		Scanner sc= new Scanner (System.in);
		System.out.println("Enter a string :" );
		String s= sc.next();
		System.out.println("Given String is :" + s );*/
		
//Program #1
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter your First Name :" );
		String s= sc.next();
		System.out.println("Enter your Last Name :" );
		String s1= sc.next();
		System.out.println("Enter your City Name :" );
		String s2= sc.next();
		System.out.println("Enter your current Salary :" );
		float f= sc.nextFloat();
		System.out.println("Enter your Expected Salary :" );
		float f1= sc.nextFloat();
		System.out.println("Are you willing to relocate to Bangalore:" );
		String s3= sc.next();
		String s4= "Yes";
		
		
		
		System.out.println(" Your First Name is :" + s );
		System.out.println("Your Last Name is :" + s1);
		System.out.println("Your current City Name is :" + s2 );
		System.out.println("Your current Salary :"+ f );
		System.out.println("Your Expected Salary :"+ f1 );
		if ( s== "yes")
		{
			System.out.println(s3 + "Yes  you are  willing to relocate to Bangalore:" );
		}
		else {
			System.out.println(s3.equalsIgnoreCase(s4) + "No  you are  willing to relocate to Bangalore:" );
		}
		
	// this code will be completed after  learning jump and exit 	
		
		
		
		
		
	}

}
