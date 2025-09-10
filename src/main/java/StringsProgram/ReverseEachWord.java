package StringsProgram;

public class ReverseEachWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="vandita pramod naik";
		String output="";
		String str="";
		String words[]=s.split(" ");
		for(String word:words)
		{
			String reword="";
			for(int i=word.length()-1;i>=0;i--)
			{
				reword=reword+word.charAt(i);
			}
			output=output+reword+" ";
		}
		System.out.println(output);
//			{
//				char c=word.charAt(i);
//				str=str+c;
//			}
//			
//		
//		
//	}
//		System.out.println(str);
//	}
}
}