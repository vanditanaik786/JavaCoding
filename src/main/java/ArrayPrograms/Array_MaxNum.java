
package ArrayPrograms;

public class Array_MaxNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {34,56,78,32,43,100,15,9};
//		System.out.println(arr.length);
		int max=arr[0];
		for(int i=1;i<arr.length;i++)
		{
			if( arr[i]>max)
			{
				max=arr[i];
				
			}
			
			
		}
		System.out.println(max);
	}

}
