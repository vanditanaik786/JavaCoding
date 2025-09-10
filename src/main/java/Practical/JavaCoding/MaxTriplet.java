package Practical.JavaCoding;

import java.util.Arrays;

public class MaxTriplet {

//Maximum product of a triplet (subsequence of size 3) in array
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {-10, -10, 5, 2,3};
		Arrays.sort(arr);

		int n=arr.length;
		
		int prod1=arr[n-1]*arr[n-2]*arr[n-3];
		System.out.println(prod1);
	}	
		
	}


