package LeetCode;

public class StringToInteger_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="1337c0d3";
		char ch[]=s.toCharArray();
		String st="";
		for(char c:ch)
		{
			if(Character.isDigit(c))
			{
				st=st+c;
			}
//			else
//			{
//				break;
//			}
		}
//		System.out.println(st);
//		s=st;
//	//	System.out.println(s);
		int num=Integer.parseInt(st);
		System.out.println(num);
	}

}
