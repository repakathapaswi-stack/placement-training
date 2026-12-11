package day2s;

import java.util.Arrays;

public class even {

	public static void main(String[] args) {
		int[]a= {1,26,35,24,5};
		int[]even=Arrays.stream(a).filter( x->x%2==0).toArray();
		long count=(int) Arrays.stream(a).filter(x->x>15).count();
        System.out.println(Arrays.toString(even));
        System.out.println(count);
        long countodd=(int)Arrays.stream(a).filter(x->x%2!=0).count();
        System.out.println(countodd);
	}

}
