package ArrayPrograms;

public class EvenNoInanArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {2,5,3,8,4,20,44,89};
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]%2==0)
			{
				System.out.println(arr[i]);
			}
		}
	}

}
