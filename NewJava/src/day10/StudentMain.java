package day10;

public class StudentMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Creating object with reference variable
		
		Student stu = new Student();
		stu.Sid = 1010;
		stu.Sname = "Giri";
		stu.grade = 'A';
		
		//Creating object without reference variable
		/*
		new Student().Sid =1011;
		new Student().Sname ="Rahan";
		new Student().grade ='B';
		new Student().printStudentData();  //Each new will create new object 
		*/
		//Output : 0 null
		

	}

}
