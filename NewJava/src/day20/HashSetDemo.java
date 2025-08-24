package day20;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo {

    public static void main(String[] args) {
        
        // Declaration
        HashSet myset = new HashSet();
        // Set mySet = new HashSet();
        // HashSet<String> mySet = new HashSet<String>();
        
        myset.add(100);
        myset.add(10.5);
        myset.add("Welcome");
        myset.add(true);
        myset.add('A'); // fixed closing parenthesis and added semicolon
        myset.add(100); // duplicate, will not be added
        myset.add(null); // null can be added once
        myset.add(null); // duplicate null, ignored
        
        //Printing Hashset 
        System.out.println(myset); //[null, A, 100, 10.5, Welcome, true]
        
        //To find the size of the Hash Set
        System.out.println("Size of the hash set"+" "+myset.size()); //6
        
        //Removing the element
        myset.remove(10.5);
        System.out.println("After removing :"+myset); //[null, A, 100, Welcome, true]
        
        //Inserting the element -- Not possible
        //Access specific element --Not possible
        
        //Convert Hash set ---> Array List
        
        ArrayList li = new ArrayList(myset);
        
        System.out.println(li);
        System.out.println(li.get(2));
        
        // Read all the elements using for each loop
        
        for(Object x:myset) {
        	System.out.println(x);
        }
        
        //Using Iterator
        
        Iterator it = myset.iterator();
        
        while(it.hasNext()) {
        	System.out.println(it.next());
        }
        
        //clearing all the elements in hashset
        
        myset.clear();
        System.out.println(myset);
        
    }

}
