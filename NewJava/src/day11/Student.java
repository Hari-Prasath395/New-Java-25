package day11;

public class Student {

	int Sid;
	String Sname;
	char grade;

	void printStudentData() {
		System.out.println(Sid + " " + Sname + " " + grade);
	}
	
	void setStudentData(int id, String name, char g) {
		Sid = id;
		Sname = name;
		grade = g;
	}
	
	//Creating a constructor
	
	Student(int id, String name, char g){
		Sid = id;
		Sname = name;
		grade = g;
	}

	
	
	
}
