package ArrayPrograms;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Practice {

	public static void main(String[] args) {
		int[] arr = { 1,2,2,3,4,4,4,5,5,5,5,5,5,4,4 };
		int currentNum=arr[0];
		int CurrentCount=1;
		int maxCount=1;
		int num=arr[0];
				
		
		for(int i=0;i<arr.length;i++)
		{
			if(currentNum==arr[i])
			{
				currentNum=arr[i];
				CurrentCount++;
			}
			else
			{
				currentNum=arr[i];
				CurrentCount=1;
			}
			if(CurrentCount>maxCount)
			{
				maxCount=CurrentCount;
				num=currentNum;
			}
		}
		System.out.println(maxCount);
		System.out.println(num);
		
		
	}

}
