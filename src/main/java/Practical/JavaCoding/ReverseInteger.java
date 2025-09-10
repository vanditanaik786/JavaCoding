package Practical.JavaCoding;

public class ReverseInteger {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num= 1234;
		int r= 0;
		int sum=0;
		

		while(num>0)
		{
			r=num%10;
			num=num/10;
			sum=(sum*10)+r;
		}
		System.out.println(sum);
	}

}
