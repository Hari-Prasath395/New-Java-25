package day12;

public class CallByReference {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Test tst = new Test();

		tst.number = 100;

		System.out.println("value before method " + tst.number);

		tst.m2(tst);

		System.out.println("Value after method " + tst.number);
	}

}
