package day9;

import java.util.Arrays;

public class MutableVsImmutable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] = {20,30,50,10};
		int b[] =a;
		
		System.out.println(Arrays.toString(a)); //[20, 30, 50, 10]
		
		Arrays.sort(a); //mutable can change
		
		System.out.println(Arrays.toString(a));//[10, 20, 30, 50]
		System.out.println(Arrays.toString(b));//[10, 20, 30, 50]

	}

}
