
package Practical.JavaCoding;

import java.util.Scanner;

public class FibonacciSeries {
	public void fibonacci(int n)
	{
		int first=0;
		int second=1;
		
		for(int i=0;i<=n;i++)
		{
			System.out.print(first+ " ");
			int next=first + second;//1,2,3
			first=second;//1,1,2
			second=next;//1,2,3
			
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter the n value");
//		int num=sc.nextInt();
		
		FibonacciSeries fb=new FibonacciSeries();
		fb.fibonacci(10);
	}

}
