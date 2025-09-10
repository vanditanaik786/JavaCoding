package ArrayPrograms;

public class Array_MinNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {34,56,78,1,32,43,100,12,6,2};
//		System.out.println(arr.length);
		int min=arr[0];
		for(int i=1;i<arr.length;i++)
		{
			if( min>arr[i])
			{
				min=arr[i];
				
			}
			
		}
		System.out.println(min);
	}
	}


