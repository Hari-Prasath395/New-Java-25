package day9;


public class StringProblems {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Method 1 length & charAt()

		String s = "Selenium";

		String rev = "";

		for (int i = s.length() - 1; i >= 0; i--) {
			rev = rev + s.charAt(i);
		}

		System.out.println(rev);
		
		//Method 2 -By converting string to character array
		
		String s1 = "Welcome";
		String reve = "";
		char ch[]=s1.toCharArray();
		
		for(int i=ch.length-1;i>=0;i--) {
			reve = reve+ch[i];
		}
		
		System.out.println("Reverse of string "+ reve);
		
		//Method 3 --String Buffer
		
		StringBuffer s2 = new StringBuffer("Welcome");
		System.out.println(s2.reverse());
		
		//Method 4 --String Builder
		
		StringBuilder s3 = new StringBuilder("welcome");
		System.out.println(s3.reverse());
		

	}

}
