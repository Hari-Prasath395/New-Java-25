package day20;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) {
		
		//Declaration 
		
		ArrayList myList = new ArrayList();
//		List myList = new ArrayList();
//		ArrayList <Integer> myList = new ArrayList<Integer>();
		
		
		myList.add(100);
		myList.add(10.5);
		myList.add("Welcome");
		myList.add(true);
		myList.add(null);
		myList.add(100);
		myList.add(null);
		myList.add('A');
		
		//To find Size of the Array List
		System.out.println("Size of an ArrayList : "+" "+ myList.size()); // 8
		
		//To print the ArrayList
		System.out.println("Printing the array list "+" "+myList);//[100, 10.5, Welcome, true, null, 100, null, A]
		
		//Insert element in the array list
		myList.add(2, "Java");
		System.out.println("After insertion :"+myList); //[100, 10.5, Java, Welcome, true, null, 100, null, A]
		
		
		//Modify the element in the Array list (modify/change/replace)
		myList.set(2, "Phython");
		System.out.println("After Replacing :"+ myList); //[100, 10.5, Phython, Welcome, true, null, 100, null, A]
		
		//Access or get the element from the array list
		System.out.println("Get the specific element from the list :"+myList.get(2)); //Phython
		
		//Reading all the elements from the arraylist
		
		// 1) using normal for loop
		/*
		for(int i=0 ; i< myList.size();i++) {
			System.out.println(myList.get(i));
		}
		
		// 2) Enhanced For Loop
		
		for( Object items:myList) {
			System.out.println(items);
		}
		
		// 3) Using iterator
		
		Iterator it  = myList.iterator();
		
		while (it.hasNext()) {
			System.out.println(it.next());
		}
		
		*/
		
		//Checking array list is empty or not
		System.out.println("To check list is empty or not" + myList.isEmpty());
		
		//To remove random elements from the list
		ArrayList list2=new ArrayList();
		list2.add(100);
		list2.add("Welcome");
		
		myList.removeAll(list2);
		System.out.println("After removing multiple elements from the list "+myList);
		
		//To remove all the elements
		myList.clear();
		System.out.println("To remove all the elements from the list :" +myList.isEmpty()); //true
		
		
	}

}
