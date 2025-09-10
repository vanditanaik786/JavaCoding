package Practical.JavaCoding;

public class Factorialofnum {

	//Without recursive function
	public  int factorial(int num)
	{
		int fact=1;
		for(int i=1; i<=num; i++)
		{
		fact= fact*i;	
		}
		return fact;
	}
	public  int fact(int num)
	
	{
		int fct;
		fct=num*factorial(num-1);
	return fct;
	
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Factorialofnum f= new Factorialofnum();
		System.out.println(f.factorial(0));
		System.out.println(f.factorial(4));
		
		System.out.println(f.fact(4));
	}

}
