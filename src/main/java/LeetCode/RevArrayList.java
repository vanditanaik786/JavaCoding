package LeetCode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RevArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String>original=new ArrayList<>();
		original.add("vandita");
		original.add("Pramod");
		original.add("Keeku");
		original.add("Peeku");
	
//Using Inbuilt method
//		Collections.reverse(original);
//		System.out.println(original);
//		
//without Using inBuilt method
		List<String>rev=new ArrayList<>();
		for(int i=original.size()-1;i>=0;i--)
		{
			rev.add(original.get(i));
		}
		System.out.println(rev);
	}

}
