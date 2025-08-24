package day18;

class Parent {
	String name = "Raja";

	void m1() {
		System.out.println("This is m1 from Parent class...");
	}
}

class Child extends Parent {
	int id = 101;

	void m2() {
		System.out.println("This is m2 from Child class...");
	}
}

public class TypeCastingObjects1 {

	public static void main(String[] args) {

		// Direct object creation for Child class
		Child ch = new Child();
		System.out.println(ch.name);  // Accessing inherited variable from Parent
		ch.m1();                      // Accessing inherited method from Parent
		System.out.println(ch.id);   // Accessing Child-specific variable
		ch.m2();                      // Accessing Child-specific method

		// === Upcasting (Child → Parent) ===
		Parent p = new Child(); // Implicit upcasting allowed

		System.out.println(p.name);  // Can access Parent's variable
		p.m1();                      // Can access Parent's method (inherited in Child)

		// The below lines will cause compile-time errors
		// because 'p' is a reference of Parent type,
		// and Parent class does not have 'id' or 'm2()'

		// System.out.println(p.id);   // ❌ Error: Cannot find symbol
		// p.m2();                     // ❌ Error: Cannot find symbol

		// To access Child-specific members, you need to downcast:
		Child c2 = (Child) p;  // Downcasting Parent reference back to Child

		System.out.println(c2.id);   // ✅ Accessing Child's variable
		c2.m2();                     // ✅ Accessing Child's method
		System.out.println(c2.name);
		c2.m1();
	}
}
