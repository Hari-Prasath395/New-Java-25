package day12;

public class CallByValue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Passing Copy of the variable only but the original variable stays the same

		Test test = new Test();

		int number = 100;

		System.out.println("Before passing :" + number);

		test.m1(number);

		System.out.println("After passing :" + number);

	}

}
