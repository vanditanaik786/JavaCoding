package LeetCode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TwoSum {

	 public static void main(String args[]) {
		 int[] nums = {2,5,6,7,4,};
	        int target = 9;
	        int sum=0;

	        for(int i=0;i<nums.length;i++)
	        {
	        	for(int j=i+1;j<nums.length;j++)
	        	{
	        		sum=nums[i]+nums[j];
	        		if(sum==target)
	        		{
	        			System.out.println(i +" ,"+ j +" and nums are : "+ nums[i] +" &"+nums[j] );
	        		}
	        	}
	        }
	        

		
//		int[] nums = {2,5,6,7};
//        int target = 9;
//        int sum=0;
//        List<Integer>lst=new ArrayList<>();
//        for(int num:nums)
//        {
//        	lst.add(num);
//        }
//        for(int i=0;i<lst.size();i++)
//        {
//        	for(int j=i+1;j<lst.size();j++)
//        	{
//        		sum=lst.get(i)+lst.get(j);
//        		if(sum==target)
//        		{
//        			System.out.println(i +" ,"+ j +" and nums are : "+ lst.get(i) +" &"+lst.get(j) );
//        		}
//        	}
//        }
        
	    }
}
