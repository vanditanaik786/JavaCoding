package LeetCode;

public class Pgm2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]={1, 2, 3, 4, 7, 8, 11};
        int sum=0;
        for(int i=0;i<arr.length;i++)
        {
            for(int j=i+1;j<arr.length;j++)
            {
              sum=  arr[i]+arr[j];
                if(sum==11)
                {
                   System.out.println(arr[i] +"+"+ arr[j]+ "="+ sum) ;
                }
            }
        }
	}

}
