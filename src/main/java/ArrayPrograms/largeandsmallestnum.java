package ArrayPrograms;

public class largeandsmallestnum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {23,67,90,12,13,100,45,9,78};
		int max=arr[0];
		int min=arr[0];

		System.out.println(arr.length);
		for (int i=1; i<arr.length;i++)
		{
			if (arr[i]>max)
			{
				max=arr[i];
			}
			else if(arr[i]<min)
			{
				min=arr[i];
			}
		}
		System.out.println("largest number "+ max);
		System.out.println("smallest number "+ min);
	}

}
