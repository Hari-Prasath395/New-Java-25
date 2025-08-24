package day11;

public class StudentMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Assigning data through object reference variable

		/*
		stu.Sid = 101;
		stu.Sname = "Joes";
		stu.grade = 'B';
//		stu.printStudentData();

		// Assign data using user defined method

		stu.setStudentData(11, "Balan", 'S');
		stu.printStudentData();
		
		*/
		Student stu = new Student(12,"Henry",'k');
		stu.printStudentData();

	}

}
