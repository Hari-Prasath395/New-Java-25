package day3;

public class IncrementOperator {

	public static void main(String[] args) {
		
		int a = 10;
//		a = a+1;
		a++;
		System.out.println(a);
		
		// Post increment

		int b = 10;
		int res = b++; // In post increment, the value of b is used first, then incremented
		System.out.println(res); // The output will be 10 because b is incremented after it is assigned to res

		// Pre Increment
		
		int c = 100;
		int result = ++c;
		System.out.println(result);
	}

}
