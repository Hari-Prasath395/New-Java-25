package day10;

public class Employee {
	
	int eid;
	String ename;
	String ejob;
	int esal;
	
	void displayDetails() {
		System.out.println(eid);
		System.out.println(ename);
		System.out.println(ejob);
		System.out.println(esal);
	}
/*
	public static void main(String[] args) {
		
		Employee emp1 = new Employee();
		
		emp1.eid=1;
		emp1.ename="Vijay";
		emp1.ejob="Designer";
		emp1.esal=500000;
		emp1.displayDetails();
		
		Employee emp2 = new Employee();
		emp2.eid=2;
		emp2.ename="Christopher";
		emp2.ejob="SEO Analyst";
		emp2.esal=1000000;
		emp2.displayDetails();
		

	}
*/
}
