package day2;
import java.util.Arrays;
public class Arrstreammin {
    static void main(String[] args) {
        int[] a = {10, 20, 30, 40};
        int sum = Arrays.stream(a).min ().orElse(0);
        System.out.println(sum);//streamMin
        int max = Arrays.stream(a).max ().orElse(0);
        System.out.println(max);//StreamMax
        double avg = Arrays.stream(a).average ().orElse(0);
        System.out.println(avg);//StreamAvg
        int [] even=Arrays.stream(a).filter(x->x%2==0).toArray();
        System.out.println(Arrays.toString(even));//StreamFilter
        long counts=Arrays.stream(a).filter(x->x%2==0).count();
        System.out.println(counts);//StreamCount(even)
        long count=Arrays.stream(a).filter(x->x%2==1).count();
        System.out.println(count);//StreamCount(odd)
    }
}
