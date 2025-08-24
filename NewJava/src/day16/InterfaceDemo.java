package day16;

// Interface declaration
interface Shape {
	int length = 10; // implicitly public static final
	int width = 20;  // implicitly public static final

	// Abstract method (must be implemented by the implementing class)
	void circle();

	// Default method (can have a body, and can be overridden if needed)
	default void square() {
		System.out.println("This is square - default method...");
	}

	// Static method (belongs to the interface, not to objects)
	static void rectangle() {
		System.out.println("This is rectangle - static method...");
	}
}

// Class implementing the Shape interface
public class InterfaceDemo implements Shape {

	// Providing implementation for the abstract method in Shape
	public void circle() {
		System.out.println("This is circle - abstract method...");
	}

	// Class-specific method (not part of the Shape interface)
	void triangle() {
		System.out.println("This is triangle...");
	}

	public static void main(String[] args) {

		// Scenario 1: Using a regular object of InterfaceDemo
		InterfaceDemo inobj = new InterfaceDemo();
		inobj.circle();       // Calls overridden abstract method
		inobj.square();       // Calls default method from interface
		Shape.rectangle();    // Calls static method from interface
		
		inobj.triangle();

		// Accessing interface variables (static + final by default)
		System.out.println(Shape.length + Shape.width); // Output: 30

		// System.out.println(inobj.length + inobj.width); // ❌ Not allowed: interface vars must be accessed via interface name

		// Scenario 2: Using interface reference to hold implementing class object
		Shape sh = new InterfaceDemo(); // Polymorphism: interface reference to child class object
		sh.circle();  // Allowed: circle() is part of Shape interface
		sh.square();  // Allowed: square() is a default method in Shape
		// sh.triangle(); // ❌ Not allowed: triangle() is not declared in Shape interface
		
//		sh.rectangle();//cannot access
		Shape.rectangle(); 
	}
}
