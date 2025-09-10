package Practical.JavaCoding;

public class MaxConsecutive1sand0s {

	//Maximum consecutive one’s (or zeros) in a binary array
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {0,1,1,1,0,0,1,0,0};
		int count=0;
		int maxCount=0;
		for(int a:arr)
		{
			if(a==1)
			{
				count++;
				
				if(count>maxCount)
				{
					maxCount=count;
				}
			}
			else 
				{
					count=0;
				}
			}
			
		
		System.out.println(maxCount);
		
		
	}

}
