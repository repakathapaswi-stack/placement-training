package day3c;

import java.util.Vector;

public class Vectors {

	public static void main(String[] args) {
		Vector<Integer>a=new Vector<>();
		a.add(20);
		a.add(30);
		System.out.println(a.add(10));
		System.out.println(a);
		a.add(2,40);
		System.out.println(a);
		System.out.println(a.get(3));
		a.set(3, 70);
		System.out.println(a);
		a.remove(3);
		System.out.println(a);
		a.remove(70);
		System.out.println(a);
		System.out.println(a.contains(20));
		System.out.println(a.indexOf(3));
		System.out.println(a.lastIndexOf(a));
		
		

	}

}
