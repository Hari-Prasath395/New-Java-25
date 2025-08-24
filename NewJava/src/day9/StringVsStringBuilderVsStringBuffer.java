package day9;

public class StringVsStringBuilderVsStringBuffer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// String -- Generally it is immutable --i.e, Not able to change

		String s = "welcome"; // The value of the main varaible remains unchanged
		s.concat("to Java"); // Unless it is stored in another varaible it will print "welcome to Java"
		System.out.println(s);// welcome

		// StringBuffer ---mutable can change

		StringBuffer s1 = new StringBuffer("Welcome");
		s1.append("to python");
		System.out.println(s1); // welcome to python

		// StringBuilder ---mutable can change

		StringBuilder s2 = new StringBuilder("Welcome");
		s2.append("to python");
		System.out.println(s2); // welcome to python
	}

}
