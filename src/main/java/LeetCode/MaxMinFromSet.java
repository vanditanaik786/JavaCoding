package LeetCode;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class MaxMinFromSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Set<Integer>set=new HashSet<>();
		set.add(23);
		set.add(45);
		set.add(78);
		set.add(4);
		System.out.println(Collections.max(set));;
		System.out.println(Collections.min(set));
	}

}
