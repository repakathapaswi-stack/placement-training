package day2;
import java.util.Arrays;
public class countoftarget {
    static void main(String[] args) {
        int []a ={8,3,5,3,9,3};
        int key =3;
        int count=0;
        //Approach1
        for(int i=0;i<a.length;i++)
        {
            if(a[i]==key)
            {
                count++;
            }
        }
        System.out.println(count);
        //Approach2
        long counts=Arrays.stream(a).filter(x->x==key).count();
        System.out.println(counts);
    }
}
