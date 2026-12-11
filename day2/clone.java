package day2;

import java.util.Arrays;

public class clone {
    static void main(String[] args) {
        int[] a = {10, 20, 30, 40};
        int[] b = Arrays.copyOf(a, 5);
        System.out.println(Arrays.toString(b));
    }
}