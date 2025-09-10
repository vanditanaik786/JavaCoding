package ArrayPrograms;
import java.util.Arrays;

public class finding_largest_number_inan_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[]= {12, 45,89,2,13};		
/*		2,45,89,12,13
		2,12,45,89,13
		2,12,13,45,89
		2,12,13,45,89 */
		
		for (int i=0; i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{
			 if ( a[i]>a[j])
			 {
				 int temp = a[i];
				 a[i]= a[j];
				 a[j]=temp;
				
			 }
			}
		}
	System.out.println(Arrays.toString(a));
	for(int i=0; i<a.length;i++)
	{
		System.out.print(a[i]);
		System.out.println("");
	}
	
	System.out.println("Maximum number is " + a[a.length-1]);
	System.out.println("Minimum number is " + a[0]);
	}

}
