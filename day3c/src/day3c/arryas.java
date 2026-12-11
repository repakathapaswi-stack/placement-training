package day3c;

import java.util.ArrayList;
import java.util.Arrays;

public class arryas {

	

	public static void main(String[] args) {
		ArrayList<Integer>a=new ArrayList<>();
		
		a.add(10);
		a.add(20);
		System.out.println(a.add(40));
		System.out.println(a.add(5));
		System.out.println(a);
		System.out.println(a.get(0));
		System.out.println(a);
		System.out.println(a.retainAll(Arrays.asList(20,30)));
		
		System.out.println(a);
		System.out.println(a.isEmpty());
		System.out.println(a);
		System.out.println(a.removeAll(a));
		System.out.println(a);
		a.sort(null);
		System.out.println(a);
		
	}

}
//*ArrayList<Integer>a=new ArrayList<>();
//a.add(a[0],5);