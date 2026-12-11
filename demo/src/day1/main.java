package day1;

import java.util.Arrays;

public class main {
	public static void main(String[] args) {
		int[] arr= {10,90,30,40,50};
		int smallest=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(smallest>arr[i]) {
				smallest=arr[i];
			}
		}
		System.out.println("Smallest is"+smallest);
	}

	
	

}
