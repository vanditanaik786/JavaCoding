package ArrayPrograms;

public class Search_an_element {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Lenear search
		
/*	int a[]= new int[6];
	 a[0]= 25;
	 a[1]= 45;
	 a[2]= 47;
	 a[3]= 89;
	 a[4]= 90;
	 a[5]= 20;
	 boolean status= false;
	
	for (int i=0; i<a.length; i++)
	{
		if (a[i]== 89)
		{
			System.out.println("Element found");
			status=true;
			break;
		}
	}
	if (status== false)
	{
		System.out.println("Element not found");	
	}*/
		
	
		
//Two dimensional array 		
		
		int a[][]= {{12,14}, {45,67}, {65,90}};
		int search_num= 65;
		boolean b=false;
		for (int i=0; i<a.length;i++)
		{
			for(int j=0; j<a[i].length ;j++)
			{
				if (a[i][j]== search_num)	
				{
					System.out.println("Element found");
					b=true;
				}
			}
			
		}
		if(b== false)
		{
			System.out.println("Element  not found");
		}
		
			
		
	}

}

