package StringsProgram;

public class reverseLastString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="vandita pramod naik";
		String rev="";
		String st2="";
		String s1="";
		String parts[]=s.split(" ");
		String lastword=parts[parts.length-1];

		for(String p:parts)
		{
		if(p.equals(lastword))
		{
			for(int i=p.length()-1;i>=0;i--)
			{
				rev=rev+p.charAt(i);
//				char c=p.charAt(i);
//				s1=s1+c;
//				st2=s1.toString();
				
			}
		}
		}
		lastword=rev;
		String output=String.join(" ",parts);
		System.out.println(output);
	}
}