package day3c;

import java.util.HashSet;

public class Hashs {

	public static void main(String[] args) {
		HashSet<Integer> a=new HashSet<>();
		a.add(10);
		a.add(20);
		a.add(30);
		a.add(40);
		HashSet<Integer> b=new HashSet<>();
		b.add(40);
		b.add(50);
		b.add(60);
		System.out.println(a);
		System.out.println(b);
		a.addAll(b);
		System.out.println(a);
		a.add(null);
		System.out.println(a);

	}

}
