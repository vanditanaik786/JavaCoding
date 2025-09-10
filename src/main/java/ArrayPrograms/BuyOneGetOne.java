 package ArrayPrograms;

import java.util.Arrays;

public class BuyOneGetOne {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {2,4,8,1,5,9,6,3,10,7};
		int sum=0;
		Arrays.sort(a);

		for(int i=1;i<a.length;i=i+2)
		{
		sum=sum+a[i];
		}	
		System.out.println(sum);
	}

}
