package day2;

import java.util.Arrays;

public class movezeroes {
    public static void main(String[] args) {
        int[] arr = {10, 30, 0, 40, 0};
        int j = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[j++] = arr[i];
            }
        }

        while (j < arr.length) {
            arr[j++] = 0;
        }

        // Print the updated array
        System.out.println(Arrays.toString(arr));
    }
}