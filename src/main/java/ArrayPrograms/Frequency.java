package ArrayPrograms;

import java.util.HashMap;
import java.util.Map;

public class Frequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[]= {1,2,2,3,2,5,6,3,5,3,6,9};
		
		Map <Integer,Integer>m=new HashMap<>();
		for(int i:a)
		{
			m.put(i, m.getOrDefault(i, 0)+1);
		}
		for(Map.Entry<Integer,Integer>entry:m.entrySet())
		{
			System.out.println(entry.getKey() +":" + entry.getValue());
		}
	}

}
