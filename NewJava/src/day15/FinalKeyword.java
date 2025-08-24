package day15;

class Test {
	final int x = 100; // 'x' is a final variable and cannot be modified once assigned
}

public class FinalKeyword {

	public static void main(String[] args) {
	
		Test tst = new Test();

//		tst.x = 200; // ❌ Error: Cannot assign a value to final variable 'x'
		System.out.println(tst.x);

	}

}
