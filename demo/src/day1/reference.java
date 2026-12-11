package day1;

import java.util.Arrays;

public class reference {

	public static void main(String[] args) {
		int[] a= {10,20,30,40};
		int[] b=a;
		a[2]=85;
		System.out.println(Arrays.toString(a));
		System.out.println(Arrays.toString(b));

	}

}
