package day19;

public class FinallyBlock {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "welcome";
		
		try {
			System.out.println(s.length());
		} 
		catch (ArithmeticException e) {
			System.out.println("Exception handled...");
		}
		finally {
			System.out.println("Entered into finally block....");
		}
	}

}
