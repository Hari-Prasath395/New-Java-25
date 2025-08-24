package day16;

public class MultipleInheritance  implements I1,I2{

	

	@Override
	public void m2() {

		System.out.println("This is m2...");
		
	}

	@Override
	public void m1() {

		System.out.println("This is m1...");
		
	}
	
	public static void main(String[] args) {

		MultipleInheritance mi = new MultipleInheritance();
		mi.m1();
		mi.m2();
		
		System.out.println(mi.x);
		System.out.println(mi.y);

	}

}
