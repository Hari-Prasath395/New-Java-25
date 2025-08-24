package day8;

import java.util.Arrays;

public class StringMethods {

	public static void main(String[] args) {
			
//		String s = "Welcome"; //Approach 1
		String s =new String("Welcome"); //Approach 2
		
		System.out.println(s);
		
		String a = "Hello";
		
		//To find the length of a string i.e how many characters present in a string
		
		int l = a.length();
		System.out.println(l);
		//or
		System.out.println(a.length());
		
		//concat() - Join String
		/*
		String s1 = "Welcome";
		String s2 = "to Java";
		String s3 = "programming";

		System.out.println(s1 + s2);
		System.out.println(s1.concat(s2));
		System.out.println(s1.concat(s2).concat(s3));
		System.out.println("Welcome" + " ".concat("to Java"));
		*/
		
		//Trim() -removes spaces from right and left sides
		/*
		String st = "  welcome  ";
		System.out.println("Before trim : " + st.length());
		String trimWord = st.trim();
		System.out.println(trimWord);
		System.out.println("After trim : " + trimWord.length());
		*/
		
		//charAt() - returns a character from a string based on Index
		//index starts from zero
		
		a = "Welcome";
		System.out.println(a.charAt(5)); // m
		
		//Contains()--returns a boolean value either true or false
		//Values in the string are case sensitive
		/*
		System.out.println(a.contains("Wel")); //true
		System.out.println(a.contains("come"));//true
		System.out.println(a.contains("welome"));//false
		*/
		//equals() & equalsIgnoreCase() -compare 2 strings
		//returns boolean value
		
		String n1 = "welcome";
		String n2 = "welcome";
		System.out.println(n1.equals(n2)); //true
		System.out.println(n1.equals("Welcome")); //false --because of case sensitivity
		System.out.println(n1.equalsIgnoreCase("Welcome")); //true
		
		
		//Replace -replace single character or 	sequence of characters in a string
		
		a = "welcome to selenium java,python,c#";
		
		System.out.println(a.replace('o', '@')); //welc@me t@ selenium java,pyth@n,c#
		System.out.println(a.replace("c#", "Ruby"));//welcome to selenium java,python,Ruby
		
		//Substring() - extract substring from the main string
		
		a= "welcome";
		
		System.out.println(a.substring(3,7));//come
		System.out.println(a.substring(2));//lcome
		
		//toUpperCase() toLowerCase() -converting the case
		
		System.out.println(a.toUpperCase());//WELCOME
		System.out.println(a.toLowerCase());//welcome
		
		//Split() - Split / divide the string in to multiple parts based on delimeter
		//Ex1
		
		a = "abc@xyz";
		String data[] = a.split("@");
		System.out.println(data[0] +" "+data[1]);//abc xyz
		
		//EX2
		
		a="abc@gmail.com";
		String []sp = a.split(("@"));
		System.out.println(sp[0]+" "+sp[1]);//abc gmail.com
		
		//Ex3
		
		String amt = "$15,09,35";
		String amtAfterReplace = amt.replace("$", "").replace(",", "");
		System.out.println(amtAfterReplace);
		
		//EX4
		
		a = "abc,123@gmail.com";
		String d[] = a.split(",");//abc   123@gmail.com
		System.out.println(d[0]);
		String d2[] =d[1].split("@");
		System.out.println(d2[0]);
		System.out.println(d2[1]);
		
		//In one single shot
		
		String first = a.split(",")[0];
		String SecondString = a.split(",")[1].split("@")[0];
		String thirdString = a.split(",")[1].split("@")[1];
		
		System.out.println(first);
		System.out.println(SecondString);
		System.out.println(thirdString);
		
		//Ex 5
		
		s = "abc 123 xyz";
		String Splited[] = s.split(" ");
		
		System.out.println(Arrays.toString(Splited));
		System.out.println(Splited[0]);
		System.out.println(Splited[1]);
		System.out.println(Splited[2]);
		
		//Problem Solving
		
		String name = "Jhon Kennedy";
		boolean checking = name.toLowerCase().contains("jhon");
		System.out.println(checking);
		//Another way
		System.out.println(name.replace('J', 'j').contains("jhon"));
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
