package StringsProgram;

public class arrayToString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="vanditapramodnaik";
		//converting to an array
		char arr[]=s.toCharArray();
		for(char c:arr)
		{
			System.out.print(c + " ");
		}
		System.out.println("");
//		System.out.println(Arrays.toString(arr));
		String st=new String(arr);
		System.out.println(st);
	}

}
