package CollectionsPrograms;

import java.util.HashMap;
import java.util.Map;

public class Practice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s[]= {"Banana","123","Orange","234","Apple","456"};
		Map<String,Integer>m=new HashMap<>();
		for(int i=0;i<s.length;i=i+2)
		{
			String key=s[i];
			int value=Integer.parseInt(s[i+1]);
			m.put(key, value);
			
		}
		for(Map.Entry<String,Integer> map:m.entrySet() )
		{
			System.out.println(map.getKey() + " : "+ map.getValue());
		}
	}

}
