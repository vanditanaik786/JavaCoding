
package ArrayPrograms;

public class LongestConsecutive {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	//	int[] arr = { 1,2,2,3,4,4,4,5,5,4,4 };
		int arr[]= {0,1,1,1,0,0,1,0,0};
		int currentNum=arr[0];
		int currentCount=1;
		
		int MaxCount=1;
		int num=arr[0];
		
		for(int i=1;i<arr.length;i++)
		{
			
			if(currentNum==arr[i])
				{
			currentNum=arr[i];
			currentCount++;
				}
			else
			{
				currentNum=arr[i];
				currentCount=1;
			}
			if(currentCount>MaxCount)
			{
				MaxCount=currentCount;
				num=currentNum;
			}
			
			
		}
		System.out.println(MaxCount +" :"+ num);
		
	}

}
