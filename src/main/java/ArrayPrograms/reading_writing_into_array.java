package ArrayPrograms;

import java.util.Scanner;
import java.util.Arrays;
public class reading_writing_into_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[]= new int [5];	
		
	Scanner sc= new Scanner(System.in);
	for (int i=0; i<a.length; i++)
	{
		System.out.println("Enter a value for the position " + i + ":");
		a[i]=sc.nextInt();
	}
	System.out.println("Printing Arrays: ");
	
	System.out.println(Arrays.toString(a));
	
	
	}

}
