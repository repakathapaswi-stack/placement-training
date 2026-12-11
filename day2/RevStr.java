package day2;
import java.util.Arrays;
public class RevStr {
    static void main(String[] args) {
        char[]s="hello".toCharArray();
        int l=0;int r=s.length-1;
        while(l<r)
        {
            char temp=s[l];
            s[l++]=s[r];
            s[r--]=temp;
        }
        System.out.println(new String(s));
    }
}
