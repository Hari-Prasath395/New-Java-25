package day12;

public class Test {

	int number;

	// CALL BY VALUE
	void m1(int number) {
		number = number + 10;
		System.out.println("The value in the method: " + number);
	}

	// CALL BY REFERENCE
	void m2(Test t) {
		t.number = t.number + 10;
		System.out.println(number);
	}

}
