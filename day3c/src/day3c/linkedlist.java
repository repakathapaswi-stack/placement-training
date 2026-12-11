package day3c;

import java.util.LinkedList;

public class linkedlist {

	public static void main(String[] args) {
		LinkedList<Integer>a=new LinkedList<>();
		a.add(10);
		a.add(20);
		System.out.println(a.add(40));
		System.out.println(a);		
		a.add(3,80);
		System.out.println(a);
		System.out.println(a.get(2));
		System.out.println(a);
		System.out.println(a.set(2, 9));
		System.out.println(a);
		a.addFirst(70);
		System.out.println(a);
		a.addLast(65);
		System.out.println(a);a.remove(2);
		System.out.println(a);
		a.removeAll(a);
		System.out.println(a);

	}

}
