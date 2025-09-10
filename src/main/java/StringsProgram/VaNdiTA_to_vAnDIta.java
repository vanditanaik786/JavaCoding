
package StringsProgram;

public class VaNdiTA_to_vAnDIta {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		String s = "VaNdiTA";
//		String st = "";
//		char[] cha = new char[s.length()];
//		for (int i = 0; i < s.length(); i++) {
//			char ch = s.charAt(i);
//			if (Character.isUpperCase(ch)) {
//				char c = Character.toLowerCase(ch);
//				cha[i] = c;
//			} else {
//				char c = Character.toUpperCase(ch);
//				cha[i] = c;
//			}
//
//		}
//		System.out.println(String.valueOf(cha));
		
		String s = "VaNdiTA";
		StringBuilder sb=new StringBuilder();
		for(int i=0;i<s.length();i++)
		{
			char c=s.charAt(i);
			if(Character.isLowerCase(c))
			{
				c=Character.toUpperCase(c);
				
			}
			else if(Character.isUpperCase(c))
			{
				c=Character.toLowerCase(c);
				
			}
			sb.append(c);
		}
		System.out.println(sb);
	}
	}


