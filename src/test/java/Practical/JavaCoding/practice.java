package Practical.JavaCoding;

import java.util.Scanner;

public class practice {
	 public static boolean isPrime(int num)
	 {
		 if (num<=1)
		 {
			 return false;
		 }
		 for(int i=2; i<=num-1;i++)
		 {
			 if(num%i==0)
			 {
				 return false;
			 }
		 }
		 return true;
	 }
	 public static void main(String[] args)
	 {
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enter a number");
		 int number=sc.nextInt();
		 
	 if ( isPrime(number))
	 {
		 System.out.println(number+ " Prime number");
	 }
	 else
	 {
		 System.out.println(number+ " not a Prime number");
	 }
	 sc.close();
	 
	 
	 }
	 
	}

