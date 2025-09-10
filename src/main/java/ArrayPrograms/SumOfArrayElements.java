package ArrayPrograms;

public class SumOfArrayElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[]= {2,4,5,9,5,100};
		int sum=0;
		for (int i=0;i<a.length;i++)
		{
			sum=sum+a[i];
		}
		System.out.println(sum);
	}

}
