package day11;

public class Greetings {

	// 1) No Params No return value

	void m1() {
		System.out.println("Hello...");
	}

	// 2) No Params Returns value

	String m2() {
		return ("Hello.. How are you ?");

	}
	
	// Takes Params No return value

	void m3(String name) {
		System.out.println("Hello " + name);
		
	}
	
	// Takes Params Returns value
	String m4(String name) {
		return ("Hello " + name);
	}
}
