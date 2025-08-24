package day19;

import java.util.Scanner;

public class ExceptionsDemo {

    public static void main(String[] args) {

        System.out.println("Program is started......");

        Scanner sc = new Scanner(System.in);

        // ===================== Example 1 =====================
        /*
        // Purpose: To demonstrate ArithmeticException
        // Scenario: If the user enters 0, division by zero will throw an exception

        System.out.println("Enter a Number");
        int num = sc.nextInt();  
        System.out.println(100 / num);  // May throw ArithmeticException if num is 0
        */

        // ===================== Example 2 =====================

        // Purpose: To demonstrate ArrayIndexOutOfBoundsException
        // Scenario: If user enters an index outside of array range (e.g., 5 or -1), it throws an exception

        int a[] = new int[5]; // Declaring an array of size 5 (valid indices: 0 to 4)

        System.out.println("Enter the position (0-4):");
        int pos = sc.nextInt(); // User provides the index

        System.out.println("Enter the value:");
        int val = sc.nextInt(); // User provides the value to store

        a[pos] = val; // If 'pos' is not in range [0-4], throws ArrayIndexOutOfBoundsException

        // ===================== Example 3 =====================
        /*
        // Purpose: To demonstrate NumberFormatException
        // Scenario: Trying to convert a non-numeric string to an integer

        String s = "welcome";
        int nums = Integer.parseInt(s);  // Throws NumberFormatException
        System.out.println(nums);
        */

        // ===================== Example 4 =====================

        // Purpose: To demonstrate NullPointerException
        // Scenario: Calling a method on a null reference

        String s1 = null;  
        System.out.println(s1.length()); // Throws NullPointerException

        System.out.println("Program is completed......");

    }

}
