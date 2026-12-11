package day2s;

import java.util.Arrays;

public class mismatch {

	public static void main(String[] args) {
		int[] a= {10,20};
		int[] b= {10,20};
		System.out.println(Arrays.mismatch(a, b));
//if a,b are different it shows=1
		//if a,b are equal it shows=-1
	}

}
