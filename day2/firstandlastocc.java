package day2;
import java.util.Arrays;
public class firstandlastocc {
    static void main(String[] args) {
        int []a={8,3,5,3,9,3};
        int t=3;
        int first=0;
        int last=0;
        for(int i=0;i<a.length;i++)
        {
          if(a[i]==t)
          {
              first=i;
          }
        }
    }
}
