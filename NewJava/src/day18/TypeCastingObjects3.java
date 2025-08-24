package day18;

public class TypeCastingObjects3 {

	public static void main(String[] args) {
		
		//Ex :1
		/*
		Object o = new String("Welcome");
		StringBuffer sb = (StringBuffer) o; //Rule 1 - yes , Rule 2 -yes , Rule 3 -Failed
		
		//Ex 2:
		
		String s = new String("Welcome");
		StringBuffer sb = (StringBuffer) s;  //Rule 1 -Failed
		*/
		
		//Ex 3:
		
		/*
		Object o = new String("Welcome");
		StringBuffer sb=(String) o;  //Rule 1 -yes , Rule 2 -Failed
		*/
		
		//Ex 4:
		/*
		String s = new String("Welcome");
		StringBuffer sb=(String) s;   //Rule 1 -yes ,Rule 2 -Failed
		*/
		
		// Ex 5;
		
		Object o = new String("Welcome");
		String s = (String) o;
		
		System.out.println(s);
		
		
		
	}

}
