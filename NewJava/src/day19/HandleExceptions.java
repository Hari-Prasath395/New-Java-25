package day19;

import java.util.Scanner;

public class HandleExceptions {

	public static void main(String[] args) {
		
		System.out.println("Program is started......");

        Scanner sc = new Scanner(System.in);
        
        /*
        //Example 1
        System.out.println("Enter a Number");
        int num = sc.nextInt(); 
        
        try {
        	System.out.println(100/num);
        }catch(ArithmeticException e) {
        	System.out.println("Invalid data provided");
        	System.out.println(e.getMessage());
        }
        
        */
        
        int a[] = new int[5]; // Declaring an array of size 5 (valid indices: 0 to 4)

        System.out.println("Enter the position (0-4):");
        int pos = sc.nextInt(); // User provides the index

        System.out.println("Enter the value:");
        int val = sc.nextInt(); // User provides the value to store
        
        try {
        	a[pos]= val;
        	System.out.println(a[pos]);
			
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Invalid Position");
			System.out.println(e.getMessage());
		}
        
        System.out.println("Program is completed......");
	}

}
