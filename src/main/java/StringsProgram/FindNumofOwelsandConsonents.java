
package StringsProgram;

public class FindNumofOwelsandConsonents {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="Welcome to java selenium";
		System.out.println(s.length());
		int count1=0;
		int count2=0;
		String s1="";
		String s2="";
		
		String str=s.replace(" ", "");
		System.out.println(str.length());
		str.toLowerCase();
		for(int i=0; i<str.length();i++)
		{
			char c=str.charAt(i);
			
			if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
			{
			
				count1=count1+1;
				s1=s1+c;
			}
			else
			{
				count2=count2+1;
				s2=s2+c;
			}			
		}
		System.out.println("Owels are "+"'"+ s1 +"'"+ " and count is " + count1);
		System.out.println("Consonents are "+ "'"+s2 + "'" + " and count is " + count2);
	}
	 
	}


