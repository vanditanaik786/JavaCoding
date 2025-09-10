package Practical.JavaCoding;

public class SwappingvarwithandwithoutThirdVar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//using 3rd variable
		int x=3;
		int y=7;
		int t;
		t=x;
		x=y;
		y=t;		
		System.out.println( "X is =  "+ x);
		System.out.println( "Y is =  "+ y);
		
		//Without using 3rd variable
		int i=2;
		int j= 4;
		
		i=i+j; //6
		j=i-j; //2
		i=i-j;//4
		System.out.println( "i is =  "+ i);
		System.out.println( "j is =  "+ j);	
		
		
	}

}
