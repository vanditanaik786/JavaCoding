package StringsProgram;

import java.util.Arrays;

public class Anagram {
	public static boolean isAnagram(String str1, String str2)
	{
		if(str1.length()!=str2.length())
		{
			return false;
		}
			char s1[]=str1.toCharArray();
			char s2[]=str2.toCharArray();
			Arrays.sort(s1);
			Arrays.sort(s2);
			return(Arrays.equals(s1, s2));
		}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String st1="listen";
		String st2="silent";
		if(isAnagram(st1,st2))
		{
			System.out.println("Strings are anagrams.");
		}
		else
		{
			System.out.println("Strings are not anagrams.");
		}
	}

}
