package LeetCode;

public class StringToInteger {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s=" -24";
		s=s.replace(" ", "");
		int num=Integer.valueOf(s);
		System.out.println(num);
		
		String s1="43";
		int number=Integer.parseInt(s1);
		System.out.println(number);
	}

}
