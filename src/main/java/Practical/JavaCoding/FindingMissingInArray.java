package Practical.JavaCoding;

import java.util.Arrays;

public class FindingMissingInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[]= {3,6,1,4,2,5,8};
		Arrays.sort(a);
//		for(int i=0;i<a.length;i++)
//		{
//			System.out.print(a[i]);
//		}
		System.out.println();
		int range=a.length+1;
		int sum=(range/2)*(range+1);
		for(int i=0;i<a.length;i++) {
			sum=sum-a[i];//35,33,30,26,21,15,7
		}
		System.out.println(sum);
		
	}


}
