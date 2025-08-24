package day11;

public class ConstuctorDemo {
	int x;
	int y;

	// Default Constructor
	ConstuctorDemo() {
		x = 10;
		y = 20;
	}

	// Parameterized Constructor

	ConstuctorDemo(int a, int b) {
		x = a;
		y = b;
	}
	
	public void sum() {
		System.out.println("sum:" +" "+(x+y));
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		ConstuctorDemo cd = new ConstuctorDemo();
//		cd.sum();
		
		ConstuctorDemo cd = new ConstuctorDemo(300,400);
		cd.sum();
	}

}
