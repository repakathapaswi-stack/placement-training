package day2s;

import java.util.Arrays;

public class Swaping {

	public static void main(String[] args) {
		int[] a= {10,20,30,40,50};
		int left=0,right=a.length-1,temp;
		while(left<right) {
			temp=a[left];
			a[left]=a[right];
			a[right]=temp;
			left++;
			right--;
		}
		System.out.println(Arrays.toString(a));
		//string swap
		char[] s="hello".toCharArray();
		int right1=s.length-1;
		while(left<right) {
			char temp1=s[left];
			s[left++]=s[right1];
			s[right1--]=temp1;
		}
		System.out.println(new String(s));

	}

}

