package day2;
import java.util.Arrays;
import java.util.*;
public class StrPal {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        char []s=str.toCharArray();
        int l = 0;
        int r = s.length - 1;
        while (l < r) {
            char temp = s[l];
            s[l++] = s[r];
            s[r--] = temp;
        }
        String p =new String(s);
        System.out.println(p);

        if(str.equals(p)){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not a Palindrome");
        }
    }

}
