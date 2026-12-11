package day1;

public class square {

	public static void main(String[] args) {
		int[] num= {1,2,3,4,5,6};
	
		for(int i=0;i<num.length;i++) {
			num[i]=num[i]*num[i];
			
		}
		for(int i=0;i<num.length;i++) {
			System.out.print(num[i]+" ");
		}
	}

}
