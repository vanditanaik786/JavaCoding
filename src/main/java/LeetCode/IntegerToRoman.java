package LeetCode;

public class IntegerToRoman {
	public static void intToRoman(int num)
	{
		int values[]= {1000,900,500,400,100,90,50,40,10,9,5,4,1};
		String symbol[]= {"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
		String st="";
		for(int i=0;i<values.length &&num>0;i++)
		{
			while(num>=values[i])
			{
				num=num-values[i];
				st=st+symbol[i];
			}
		}
		System.out.println(st);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		intToRoman(3749);
		intToRoman(20);
	}

	//MMMDCCXLIX
	//MMMDCCXLIX

}

