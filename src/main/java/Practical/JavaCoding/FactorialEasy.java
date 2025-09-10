
package Practical.JavaCoding;

import java.util.Scanner;

public class FactorialEasy {
	
	public static long factorial(int num)
	{
		long factorial=1;
		for(int i=1;i<=num;i++)
		{
			factorial=factorial*i;
		}
		return factorial;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int number =sc.nextInt();
		System.out.println(factorial(number));
	}

}
