package day2s;

import java.util.Arrays;

public class copyof {

	public static void main(String[] args) {
		int[]a= {10,20,30,40};
		int[]b= {0,0,0,0};
		Arrays.copyOf(a, 1);
		System.out.println(Arrays.toString(a));
		
		

	}

}
