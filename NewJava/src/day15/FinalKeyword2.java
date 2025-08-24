package day15;

class Test1 {
	final void m1() {
		System.out.println("This is m1 from class Test1..");
	}
}

class Test2 extends Test1 {
	// ❌ Error: Cannot override the final method from Test1
//	void m1() {
//		System.out.println("This is m1 from class Test2..");
//	}
}

/*
 * The method m1() in Test1 is declared as final, which means it cannot be
 * overridden in any subclass.
 * 
 * In Test2, the attempt to override m1() causes a compile-time error because
 * overriding a final method is not allowed in Java.
 *
 */
public class FinalKeyword2 {

	public static void main(String[] args) {
		/*
		 * The method m1() in Test1 is declared as final, which means it cannot be
		 * overridden in any subclass.
		 * 
		 * In Test2, the attempt to override m1() causes a compile-time error because
		 * overriding a final method is not allowed in Java.
		 */

	}

}
