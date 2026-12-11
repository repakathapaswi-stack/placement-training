package day2s;

public class removeduplicate {

	public static void main(String[] args) {
		int[] a= {1,2,1,2,3,4};
		int j=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]==0||a[i]!=a[j-1]) {
				a[j]=a[i];
				j++;
			}
		}

	}

}
