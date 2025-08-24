package day3;

public class OperatorsDemo {
	
	public static void main(String[] args) {
		
		//1) Arithmetic operators + - * / %
		
		int a = 20, b = 10;

		System.out.println("Sum of a & b is: " + (a + b));
		System.out.println("Sub of a & b is: " + (a - b));
		System.out.println("Mul of a & b is: " + (a * b));
		System.out.println("Div of a & b is: " + (a / b)); // Give quotient value
		System.out.println("Mod of a & b is: " + (a % b));  // Give Reminder value
		
		//2) Relational / Comparison operators > < >= <= != ==
		//Returns boolean value
		
		System.out.println("Greater than of a & b is: " + (a > b));
		System.out.println("Less than of a & b is: " + (a < b));
		System.out.println("Greater than equal to of a & b is: " + (a >= b));
		System.out.println("Less than equal to of a & b is: " + (a <= b));
		System.out.println("Not equal to of a & b is: " + (a != b));
		System.out.println("equal to equal to of a & b is: " + (a == b));
		
		//3) Logical operators && || !
		//Returns boolean value
		//works between 2 boolean values
		
		boolean x = true;
		boolean y = false;

		System.out.println(x && y); // false
		System.out.println(x || y); // true
		System.out.println(!x); // false
		System.out.println(!y); // true
		
		boolean b1 = 10 > 20;
		System.out.println(b1); // false

		boolean b2 = 20 > 10;
		System.out.println(b1); // true

		System.out.println(b1 && b2); // false
		System.out.println(b1 || b2); // true
		
		System.out.println((10 < 20) && (20 > 10)); //true
		System.out.println((10 < 20) || (20 > 10)); //true
		
		System.out.println(!(10<20)); //false
		
		
		
		
		
		
		
	}

}
