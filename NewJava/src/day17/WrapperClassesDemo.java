package day17;

public class WrapperClassesDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		primitives 
		
		int i = 10;
		float f =10.23f;
		boolean b = true;
		char c = 'A';
		double d = 10.5;
		
		//converting primitives to object type is called Autoboxing
		
		Integer iobj = i;
		Float fobj = f;
		Boolean bobj = b;
		Character cobj = c;
		Double dobj = d;
		
		System.out.println(iobj);
		System.out.println(bobj);
		System.out.println(iobj);
		System.out.println(cobj);
		System.out.println(dobj);
		
		//converting object type to primitives is called Auto unboxing
		
		int intvalue = iobj;
		boolean boolvalue = bobj;
		char charvalue = cobj;
		double doublevalue = dobj;
		float floatvalue = fobj;
		
		System.out.println(intvalue);
		System.out.println(boolvalue);
		System.out.println(charvalue);
		System.out.println(doublevalue);
		System.out.println(floatvalue);
		
		
	}

}
