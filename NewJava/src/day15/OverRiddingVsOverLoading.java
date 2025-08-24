package day15;

class ABC {
	void m1(int a) {
		System.out.println(a);
	}

	void m2(int b) {
		System.out.println(b);
	}
}

class xyz extends ABC{
	void m1(int a) {
		System.out.println(a*a);  //overridding
	}
	
	void m2(int b) {
		System.out.println(b*b); //overridding
	}
	
	void m2(int a, int b) {
		System.out.println(a+b);  //overloading
	}
	
}

public class OverRiddingVsOverLoading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		xyz xyzobj = new xyz();
		xyzobj.m1(10);
		xyzobj.m2(5);
		xyzobj.m2(10, 30);

	}

}
