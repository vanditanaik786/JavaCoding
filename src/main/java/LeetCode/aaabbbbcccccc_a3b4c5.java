package LeetCode;

import java.util.Map;
import java.util.TreeMap;

public class aaabbbbcccccc_a3b4c5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="acdbcedbab"; //a2b3c2d2e1
		
		Map<Character,Integer> map=new TreeMap<>();
		for(int i=0;i<s.length();i++)
		{
			char c=s.charAt(i);
			map.put(c,map.getOrDefault(c, 0)+1);
		}
		StringBuilder sb=new StringBuilder();
		for(Map.Entry<Character,Integer>m:map.entrySet())
		{
			sb.append(m.getKey()).append(m.getValue());
		}

		System.out.println(sb.toString());
	}

}
