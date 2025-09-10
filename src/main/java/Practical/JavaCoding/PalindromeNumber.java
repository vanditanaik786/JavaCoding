package Practical.JavaCoding;

public class PalindromeNumber {
	public static void isPalindromenum(int num)
	{
	//151= rev 151
	
			int r=0;
			int sum=0;
			int t=num;
			
			while(num>0)
			{
				r=num%10;
				num=num/10;
				sum=(sum*10)+r;
			}
			if(sum==t)
			{
				System.out.println("yes");
			}
			else {
				System.out.println("no");
			}

		
		}
		public static void main(String[] args)
		{
			isPalindromenum(121);
		}
	}	
