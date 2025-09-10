package LeetCode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupAnagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String strs[] = {"eat","tea","tan","ate","nat","bat"};
		Map<String, List<String>> map = new HashMap<>();
		for(String st:strs)
		{
			char ch[]=st.toCharArray();
			Arrays.sort(ch);
			String key=new String(ch);

			// add word to map
            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(st);
        }

        // print groups
        System.out.println(map.values());

			
			
		}
	
		
		
	

}
