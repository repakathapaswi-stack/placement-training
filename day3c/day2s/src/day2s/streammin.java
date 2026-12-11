package day2s;

import java.util.Arrays;

public class streammin {

	public static void main(String[] args) {
		int[]a= {10,20,30,40};
		int avg=(int) Arrays.stream(a).average().orElse(0);
		System.out.println(avg);
		
//same to min,max,avg
	}

}
