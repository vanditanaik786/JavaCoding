package ArrayPrograms;

public class Arrays1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//Declaring an Array
		//1st approach
/*		int a[] = new int [5];
		a[0]=100;
		a[1]=200;
		a[2]=300;
		a[3]=400;
		a[4]=500;
		System.out.println(a[4]);*/
		
//2nd Approach
	//	int a[]= {100,200,300,400,500,600};
	
//Finding Length of an array 
/*		int a[] = new int [5];
		a[0]=100;
		a[1]=200;
		a[2]=300;
		a[3]=400;
		a[4]=500;
//
		System.out.println(a.length);
		
// reading all the records using loops
		for (int i=0; i<a.length;i++)
		{
			System.out.println(a[i]);
				
		}*/
			
// two dimensional arrays
		int a[][]= new int [3][2];
		
		a[0][0]=100;
		a[0][1]=200;
		a[1][0]=300;
		a[1][1]=400;
		a[2][0]=500;
		a[2][1]=600;
		
/*		int a1[][]= { {100,200},{300,400},{500,600}};
		System.out.println("length " + a1.length);
		System.out.println("length " + a[0].length);
		for (int i=0; i<a1.length;i++)
		{
			for (int j=0;j<a1[i].length; j++ )
			{
			System.out.print(a[i][j] + " ");
			}
			System.out.println();
		} */
		
//Enhanced for loop
		for ( int arr[] : a)
		{
			for (int x : arr) {
				System.out.print(x + " ");
			}
			System.out.println();	
		}
			
		
	}

}
