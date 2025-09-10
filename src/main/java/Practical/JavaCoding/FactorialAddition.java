package Practical.JavaCoding;

public class FactorialAddition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num=145;
	 	int r=0;
	 	int sum=0;
	 	while(num>0)
	 	{
	 		
	 		r=num%10;
	 		num=num/10;
	 		int fact=1;
	 		for(int i=1;i<=r;i++)
	 		{
	 			
	 			fact=fact*i;
	 			
	 		}
	 		sum=sum+fact;
	 		
	 	}
	 	System.out.println(sum);
	}

}
