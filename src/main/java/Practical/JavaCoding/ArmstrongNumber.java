
package Practical.JavaCoding;

public class ArmstrongNumber {
	public static void isArmstrongNumber(int num){
		// 153= 1*1*1 + 5*5*5 +3*3*3 =153
		{
			int r=0;
			int cube=0;
	//		int t;
			
			int t=num;
			
			while(num>0)
			{
				r= num %10;  // get reminder
				num=num/10; // 
				cube=cube+(r*r*r);			
			}
			if(t==cube)
			{
				System.out.println("This is Armstrong number");
			}
			else
			{
				System.out.println("This is not Armstrong number");
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	isArmstrongNumber(153);
//		ArmstrongNumber a=new ArmstrongNumber();
//		a.isArmstrongNumber(156);
	}

}
