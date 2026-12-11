package day2s;

public class Countalg {

	public static void main(String[] args) {
		int[]a= {1,2,3,4,3,4};
		int target=4;
		int count=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]==4) {
				count++;
			}
			
			
		}
		System.out.println(count);

	}

}
