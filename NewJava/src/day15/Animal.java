package day15;

public class Animal {

	String color = "white";
	
	void eat() {
		System.out.println("eating....");
	}
	
	Animal(){
		System.out.println("This is Animal...");
	}
	
	Animal(String name){
		System.out.println(name);
	}

}

class Dog extends Animal{

	String color = "Black";

	void displayColor() {
		System.out.println(super.color);
	}
	
	void eat() {
//		System.out.println("eating bread...");
		
		super.eat();
	}
	
	Dog(){
		super();//even if super is not mentioned also the parent class constuctor will be invoked
//		System.out.println("This is Dog...");
	}
	
	Dog(String name){
		super(name);
	}
}
