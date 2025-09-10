package CollectionsPrograms;

import java.util.HashMap;
import java.util.Map;

public class StringToMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s[]= {"Banana","123","Orange","234","Apple","456"};
		Map<String, Integer>m=new HashMap<>();
		for(int i=0; i<s.length;i=i+2)
		{
			String Key=s[i];
			int value=Integer.parseInt(s[i+1]);
			m.put(Key, value);
		}
		System.out.print(m);
		for(Map.Entry<String, Integer>entry:m.entrySet())
		{
			System.out.println(entry.getKey() + ":" + entry.getValue());
		}
	}

}
