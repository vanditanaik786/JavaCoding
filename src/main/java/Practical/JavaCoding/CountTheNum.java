package Practical.JavaCoding;

public class CountTheNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
		int i=12357836;
		int n=0;
		
		
		while (i>0)
		{
		i=i/10;
			n=n+1;
		}
		System.out.println(n);
	}

}
