package day1;

public class avg {

	public static void main(String[] args) {
		int[] num= {1,2,3,4};
		int avg=0;
		int sum=0;
		for(int i=0;i<num.length;i++) {
			sum=sum+i;
			avg=sum%num.length;
		}
		System.out.println(avg+.2f);

	}

}
