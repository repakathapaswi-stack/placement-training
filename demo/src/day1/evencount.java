package day1;

public class evencount {

	public static void main(String[] args) {
		int even=0;
		int odd=0;
		int[]num= {10,21,32,43,54};
		for(int i=0;i<num.length;i++) {
			if(num[i]%2==0) {
				even++;
			}
			else {
				odd++;
			}
		}
		System.out.println("no of even :"+even);
		System.out.println("no of odd :"+odd);

	}

}
