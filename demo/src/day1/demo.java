package day1;

public class demo {

	public static void main(String[] args) {
		int[] arr= {2,3,4,5};
		int product=1;
		for(int i=1;i<arr.length;i++) {
			product=arr[i]*product;
		}
	}

}
