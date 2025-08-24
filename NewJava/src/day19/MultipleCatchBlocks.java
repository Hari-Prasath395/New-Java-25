package day19;

import java.util.Scanner;

public class MultipleCatchBlocks {

	public static void main(String[] args) {

		System.out.println("Program is started......");

		Scanner sc = new Scanner(System.in);

		String s1 = null;

		try {
			System.out.println(s1.length());
		}
		catch(Exception e) {
			System.out.println("Exception handled ....");
		}
		
		
		
		/*
		catch (ArithmeticException e) 
		{
			System.out.println("Handled Arithmatic expection....");
		} 
		catch (NumberFormatException e) 
		{
			System.out.println("NumberFormatException is handled...");
		}
		catch (NullPointerException e) 
		{
			System.out.println("Null ointer exception handled");
		}
		*/
		System.out.println(s1.length());

		System.out.println("Program is completed......");

	}

}
