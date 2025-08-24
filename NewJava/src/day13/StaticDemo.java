package day13;

public class StaticDemo {

	static int a = 10; // static variable
	int b = 17; // non-static variable

	static void m1() {
		System.out.println("this is m1 as static method");
	}

	void m2() {
		System.out.println("this is m2 as non static method");
	}
	
	void m() {
		System.out.println(a);
		System.out.println(b);
		m1();
		m2();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println(a);
		m1();
		
		
		/*
		System.out.println(b);//we cannot access because b is non static
		m2(); //we cannot access because m2 is non static

		*/
		
		StaticDemo sd = new StaticDemo();
//		System.out.println(sd.b=20);
//		sd.m2();
		
		sd.m();
	}

}
