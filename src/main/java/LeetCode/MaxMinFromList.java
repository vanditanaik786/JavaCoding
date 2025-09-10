package LeetCode;

import java.util.ArrayList;
import java.util.Collections;

public class MaxMinFromList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<Integer>list=new ArrayList<>();
		list.add(12);
		list.add(45);
		list.add(56);
//		Collections.sort(list);
//		System.out.println(list);
//		System.out.println(list.get(0));;
//		System.out.println(list.get(list.size()-1));;
		
		System.out.println(Collections.max(list));;
		System.out.println(Collections.min(list));;
		
		
	}

}
