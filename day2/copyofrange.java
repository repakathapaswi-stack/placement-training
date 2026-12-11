package day2;

import java.util.Arrays;

public class copyofrange {
    static void main(String[] args) {
        int[] a = {10, 20, 30, 40,50};
        int[] b = Arrays.copyOfRange(a, 1,4);
        System.out.println(Arrays.toString(b));
    }
}
