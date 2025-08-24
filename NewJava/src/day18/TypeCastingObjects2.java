package day18;

class Animal{}
class Dog extends Animal{}
class Cat extends Animal{}


public class TypeCastingObjects2 {

public static void main(String[] args) {
//		
//		//Rule 1 : Conversion is valid or not
//		// The type of 'd' and 'c' must have some relation ship (either parent to child or child to parent)
//		
//		Animal an = new Animal();
//		Cat ct=	(Cat) an; //valid as per rule 1
//		
//		Dog dg = new Dog();
//		Cat ct=(Cat)dg; //invalid as per rule 1
//		
//		//Rule 2: Assignment is valid or not
//		//C must be either same or child of A
//		
//		Animal an =new Dog();
//		Cat ct=	(Cat) an; // valid as per rule 2.
//		
//		
//		Animal an = new Dog();
//		Cat ct = (Dog) an; //invalid as per Rule 2
//		
//		//Rule 3: The underlying object type of 'd' must be either same or child of 'C'
//		
//     	Animal an = new Dog();
//     	Cat ct = (Cat) an;  //invalid as per rule 3 --will get run time error
     	
     	//Rule 1,Rule 2,Rule 3
     	
		Animal an = new Dog();
		Dog dg = (Dog) an;  //rule 1 =yes ,rule 2= yes; rule 3=yes
     	
     	
	}

}
