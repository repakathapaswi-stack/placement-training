package day2;
import java.util.*;
import java.util.Arrays;
public class Remdup {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i=0;i<a.length;i++)
        {
            a[i]=sc.nextInt();
        }
        int j=0;
        for(int i=0;i<a.length;i++)
        {
            if(j==0||a[i]!=a[j-1]){
                a[j]=a[i];
                j++;
        }
        }
        System.out.println("k= "+j);
        System.out.println(Arrays.toString(Arrays.copyOf(a,j)));
    }
}
