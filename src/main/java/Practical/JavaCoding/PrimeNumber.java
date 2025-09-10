package Practical.JavaCoding;


public class PrimeNumber {
	public static boolean isPrime(int num) {
		if (num <= 1)
		{
			return false;
		} 
		else 
		{
			for (int i = 2; i < num; i++) 
			{
				if (num % i == 0) 
				{
					return false;

				}
			}
		}
		return true;
	}
	
	public static void getPrimeNum(int num)
	{
		for(int i=2; i<=num;i++)
		{
			if(isPrime(i))
			{
				System.out.print(i+"  ");
			}
		}
	}

	public static void main(String[] args) {

		if (isPrime(2)) {
			System.out.println("The given number is  a prime number");
		} else {
			System.out.println("The given number is not a prime number");
		}
		getPrimeNum(9);
		
	}
	
	
	}


