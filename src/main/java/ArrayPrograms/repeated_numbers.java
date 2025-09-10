package ArrayPrograms;

public class repeated_numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[]= {10,20, 30,30,40,20, 20, 10, 20};
		int num= 20;
		int count =0;
		
		for (int i=0; i<a.length; i++)
		{
			if ( a[i]==num)
			{
				System.out.println(a[i]);
				count =count+1; //  or count ++
			}
			
		}
		
		System.out.println(count);
		
	}

}
