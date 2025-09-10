
package LeetCode;

import java.util.ArrayList;
import java.util.LinkedList;

public class ArrayListToLinkedList {

	public static void main(String[] args) {
		ArrayList<Integer>list=new ArrayList<>();
		list.add(12);
		list.add(45);
		list.add(56);
		
		LinkedList<Integer> Llist=new LinkedList<>(list);
		Llist.add(100);
		System.out.println(Llist);
		System.out.println(list);
		
		ArrayList<Integer> NewList=new ArrayList<>(Llist);
		NewList.add(102);
		System.out.println(NewList);

	}

}
