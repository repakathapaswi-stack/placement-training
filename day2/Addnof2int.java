package day2;
import java.util.*;
import java.util.Arrays;
public class Addnof2int {

        public static int add(int a, int b) {
            // Creates a string with 'a' spaces and a string with 'b' spaces
            String strA = String.format("%" + a + "s", "");
            String strB = String.format("%" + b + "s", "");

            // Concatenates them and returns the total character count
            return (strA + strB).length();
        }

        public static void main(String[] args) {
            int num1 = 15;
            int num2 = 27;
            System.out.println("Sum: " + add(num1, num2)); // Output: 42
        }

    //hm - add of 2 integers w/o operators(arithmetc, binary) +,- or any built in functions
}
