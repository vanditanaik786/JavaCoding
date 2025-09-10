package ArrayPrograms;

import java.util.Scanner;

public class ArrayInput {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num[]= new int [5];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter numbers");
		for(int i=0; i<num.length;i++)
		{
			num[i]=sc.nextInt();
		}
		System.out.println("Entered numbers are");
		for(int j=0; j<num.length;j++)
		{
			System.out.println(num[j]);
		}
	}

}
