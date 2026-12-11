package day2;
import java.util.Arrays;
public class arrdsc {
    static void main(String[] args) {
            int[][] a = {{1, 2}, {3, 5}};
            int[][] b = {{1, 2}, {3, 4}};
            System.out.println(Arrays.deepEquals(a,b));
        }
}
