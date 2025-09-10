package Practical.JavaCoding;

import java.util.Scanner;

public class PrimeNumbers {
	
	public static boolean isPrime(int num)
	{
		if(num<=1)
		{
			return false;
		}
	for(int i=2; i<=num-1;i++)
	{
		if (num%i==0)
		{
			return false;
		}
	}
	return true;
	}
	public static void getprimenum(int num)
	{
		for(int i=2; i<num;i++)
		{
			if(isPrime(i))
			{
				System.out.print (i +" ");
			}
		}
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int number =sc.nextInt();
		if (isPrime(number))
		{
			System.out.println(number +" prime number");
		}
		else
		{
		System.out.println(number +" not a prime number");
		}
		
		System.out.println("no.s are");
		getprimenum(number);
		sc.close();
	}

}
