package Practical.JavaCoding;

import java.util.Scanner;

public class ArmstrongNumbers {
	public static boolean isArmstrongnum(int num)
	{
		int r=0;
		int cube=0;
		int t;
		t=num;
		
		while(num>0)
		{
		r=num%10;//3,5,1
		num=num/10;//15,1,0.1
		cube=cube+(r*r*r);//0+27,27+125=152,1
		}
		if ( cube==t)
		{
			return true;
		}
		
		return false;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		isArmstrongnum(153);
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a num");
		int number=sc.nextInt();
		if (isArmstrongnum(number))
		{
			System.out.println(("armstrong"));
		}
		else 
		{
			System.out.println(("nt a armstrong"));
		}
	}

}


