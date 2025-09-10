package ArrayPrograms;

import java.util.Arrays;

public class Array_Reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {2,7,5,8,9};
		
		System.out.println(arr.length);
		System.out.println( "After reverse");
		for (int i=arr.length-1; i>=0; i--)
		{
		
			System.out.println( arr[i]);
		}
	}
}
