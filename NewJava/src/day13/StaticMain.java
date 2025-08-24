package day13;

public class StaticMain {

	public static void main(String[] args) {
		
			// TODO Auto-generated method stub

			System.out.println(StaticDemo.a);
			StaticDemo.m1();
			
			
			/*
			System.out.println(b);//we cannot access because b is non static
			m2(); //we cannot access because m2 is non static

			*/
			
			StaticDemo sd = new StaticDemo();
//			System.out.println(sd.b=20);
//			sd.m2();
			
			sd.m();

	}

}
