package LeetCode;

public class BestTimeTosell {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {8,1,5,3,6,4,8,1,9};
		int min=Integer.MAX_VALUE;
		int maxProfit=0;
		int buyPrice=0;
		int sellPrice=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]<min)
			{
				min=arr[i];
			}
			int currentprofit=arr[i]-min;
			if(currentprofit>maxProfit)
			{
				maxProfit=currentprofit;
				  buyPrice = min;
	                sellPrice = arr[i];
			}
			
		}
		
		System.out.println(maxProfit );
		System.out.println(buyPrice);
		System.out.println(sellPrice);
	}

}
