package day5;

public class ForLoopDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// print numbers from 1....10

		for (int i = 0; i <= 10; i++) {
			System.out.println(i);
		}

		// print only even numbers

		for (int i = 2; i <= 10; i += 2) {
			System.out.println(i);
		}
		
		for (int i = 0; i <= 10; i++) {
			if (i % 2 == 0) {
				System.out.println(i);
			}
		}
		
		
		//Example 3 : 10.......1
		
		for (int i = 10; i >= 1; i--) {
			System.out.println(i);
		}
	}

}
