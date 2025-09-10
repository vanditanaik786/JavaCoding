package Practical.JavaCoding;

import java.util.Arrays;

public class SecondLargest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {2,4,6,1,5};
		Arrays.sort(arr);
		int largest=arr[arr.length-1];
		for(int i=arr.length-2;i>=0;i--)
		{
			if(arr[i]!=largest)
			{
			System.out.println(arr[i]);
			return;
			}
			
		}
	}

}
