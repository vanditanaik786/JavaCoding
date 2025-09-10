package ArrayPrograms;

import java.util.Arrays;

public class Sorting_an_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		//Sorting Numbers Using Built in functions
		
		int a[]= new int [5];
		a[0]= 34;
		a[1]= 39;
		a[2]= 67;
		a[3]= 23;
		a[4]= 31;
		
		String s= Arrays.toString(a);
		System.out.println("before sorting " + s);
		Arrays.sort(a);
		String s1=  Arrays.toString(a);
		System.out.println("after sorting " + s1);
		
		
		
		
	}

}
