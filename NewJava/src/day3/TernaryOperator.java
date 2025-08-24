package day3;

public class TernaryOperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//var = exp ? result1 : result2;

		int a = 100, b = 200;

		int res = (a < b) ? a : b;
		
		System.out.println(res);
		
		//Example 2
		
		int person_age = 2;

		String result = (person_age >= 18) ? "Eligible to vote" : "Not Eligible";
		System.out.println(result);
		
		//Example 3
		
		int x = (1 == 1) ? 100 : 200;
		System.out.println(x);//100

	}

}
