package day14;

class A {
	int a;

	void display() {
		System.out.println(a);
	}
}

class B extends A {
	int b;

	void showcase() {
		System.out.println(b);
	}

}

class C extends B{
	int c;
	
	void print() {
		System.out.println(c);
	}
}

public class InheritanceTypes {

	public static void main(String[] args) {
		/*
		B bobj = new B();
		bobj.a = 10;
		bobj.display();

		bobj.b = 20;
		bobj.showcase();
		*/
		
		C cobj = new C();
		cobj.a=99;
		cobj.b=97;
		cobj.c=98;
		
		cobj.print();
		cobj.display();
		cobj.showcase();

	}

}
