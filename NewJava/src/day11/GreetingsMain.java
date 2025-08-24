package day11;

public class GreetingsMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Greetings greet = new Greetings();
		// 1)
		greet.m1();

		// 2)
		String s = greet.m2();
		System.out.println(s);

		System.out.println(greet.m2());
		
		//3)
		greet.m3("Feroz");

		// 4)
		String s2 = greet.m4("Jhon");
		System.out.println(s2);
		

	}

}
