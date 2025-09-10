package StringsProgram;

public class Reverse2ndWord_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="vandita pramod naik Hinnur";
		String s1[]=s.split(" ");
		String word=s1[1];
		String word1=s1[3];
		String output="";
		
		for(int j=0;j<s1.length;j++)
		{
			if(s1[j].equals(word)||s1[j].equals(word1))
			{
				String str="";
			for(int i=s1[j].length()-1;i>=0;i--)
			{
				str=str+s1[j].charAt(i);
				
			}
			s1[j]=str;
				
			}
		}
				
			output=String.join(" ", s1);
			System.out.println(output);
		
	}

}

