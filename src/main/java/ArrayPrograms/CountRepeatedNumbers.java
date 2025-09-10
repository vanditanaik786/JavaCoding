
package ArrayPrograms;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class CountRepeatedNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num[]= {1,4,3,5,3,1,20,20,6,4,3,2,1};
		
		Map<Integer, Integer> m=new HashMap<>();
		for(int numbers: num)
		{
			m.put(numbers, m.getOrDefault(numbers,0)+1);
		}
		System.out.println(m);
		for(Entry<Integer, Integer> entry:m.entrySet()) {
			System.out.println(entry.getKey() +" appears " + entry.getValue()+" times");
		}
	}

	

}
