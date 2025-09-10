package ArrayPrograms;

public class addTwoArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[]= {1,2,3};
		int b[]= {4,5,6};
		int sum=0;
		
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<=b.length;j++)
			{
				sum=a[i]+b[i];
			}
			System.out.print(sum + " ");
		}
		
		
	}

}
