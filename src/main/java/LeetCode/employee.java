package LeetCode;

public class employee {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String arr[]= {"vandita","90","pramod","99","keeku","28"};
		int max=Integer.MIN_VALUE;
		
		//	for(int i=0;i<arr.length;i++)
			for (String s : arr)
			{
				try
				{
				int num=Integer.parseInt(s);
				if(num>max)
				{
					max=num;
				}
				
			}
		
		catch(NumberFormatException e)
				{
			
				}
		
	
	}
			System.out.println(max);
	}
}
