package day5;

public class WhileLoopDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Example : Print numbers from 1 to 10
		/*
		int i = 1;
		while (i <= 10) {
			System.out.println(i);
			i++;
		}
		*/
		
		// Example : Print HELLO 10 times
		
		int i = 1;
		while (i < 11) {
			System.out.println("Hello");
			i++;
		}
		
		// Example : Print Even Numbers from 1 to 10
		
		int j = 2;
		while (j <= 10) {
			System.out.println(j);
			j = j + 2;
		}
		
		//method 2
		
		int k = 1;

		while (k <= 10) {
			if (k % 2 == 0) {
				System.out.println(k);
			}
			k++;
		}
		
		//Example 4 print 10,9,7,......1
		
		int l = 10;

		while (l >= 1) {
			System.out.println(l);
			l--;
		}

	}

}
