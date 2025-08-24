package day17;

public class DataConversion {

	public static void main(String[] args) {
		
		
		//Scenario 1: String ---> int,double,bool,char(not possible)
		
		//String ---> int
		//String s = "Welcome"  ; // Cannot convert to number.
		
		/*
		String S1 = "10";
		String S2 = "20";
		
		int sum = Integer.parseInt(S1)+Integer.parseInt(S2);
		System.out.println(sum);
		*/
		
		//String--->boolean
		
		String s1 = "10.32";
		String s2 = "20.22";
		
		double sum = Double.parseDouble(s1)+Double.parseDouble(s2);
		System.out.println(sum);
		
		//String ---> boolean
		
		String x = "true";
		
		boolean bool = Boolean.parseBoolean(x);
		System.out.println(bool);
		
		
		//String ---> char --cannot convert -not possible
		
		
		//Scenarion 2: int ,double,bool,char ---> String
		
		int x1 = 100;
		String s = String.valueOf(x1);
		
		
		double db = 10.23;
		String  d1 = String.valueOf(db);
		
		boolean b1 = false;
		String bo = String.valueOf(b1);
		
		char  ch = 'A';
		String ch1=String.valueOf(ch);
		
		
		//Scenario 3:
		
		int a = 10;
		double a1 = a;
		System.out.println(a1);  //10.0 
		
		double d = 10.5;
		int d2 = (int)d;
		System.out.println(d2); //10
		
		
		
		
		
		
		

	}

}
