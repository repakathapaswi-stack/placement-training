package day2;

import java.util.Arrays;

public class Arraysset {
    static void main(String[] args) {
        int[] a = new int[100];
        Arrays.setAll(a, i -> (i + 1) * 10);
        System.out.println(Arrays.toString(a));
    }
}
