package StringsProgram;

public class ReverseEachWord_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="vandita pramod naik Hinnur";
		String s1[]=s.split(" ");
		for(String st:s1)
		{
			for(int i=st.length()-1;i>=0;i--)
			{
				char ch=st.charAt(i);
				System.out.print(ch);			
			}
			System.out.println();
			}
			
		}
	

	}


