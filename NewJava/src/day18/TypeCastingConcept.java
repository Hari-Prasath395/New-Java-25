package day18;

public class TypeCastingConcept {

    /*
     * Type Casting in Java
     * ----------------------
     * Type casting is the process of converting one data type into another.
     * It is mainly of two types:
     *
     * 1. Upcasting (Widening) - Converting a smaller data type to a larger one
     *    - This is done automatically by Java (implicit casting)
     *    - Example: int → long, float → double
     *
     * 2. Downcasting (Narrowing) - Converting a larger data type to a smaller one
     *    - This must be done manually by the programmer (explicit casting)
     *    - Example: long → int, double → float
     */

    public static void main(String[] args) {

        // === Upcasting (Widening Conversion) ===
        // Converting int to long (automatic)
        int intValue = 100;
        long longValue = intValue;
        System.out.println("Upcasting int to long: " + longValue);  // Output: 100

        // Converting float to double (automatic)
        float floatValue = 10.5f;
        double doubleValue = floatValue;
        System.out.println("Upcasting float to double: " + doubleValue);  // Output: 10.5

        // === Downcasting (Narrowing Conversion) ===
        // Converting long to int (manual)
        long bigLongValue = 10000000L;
        int smallIntValue = (int) bigLongValue;
        System.out.println("Downcasting long to int: " + smallIntValue);  // Output: 10000000

        // Converting double to float (manual)
        double bigDoubleValue = 13232.2132;
        float smallFloatValue = (float) bigDoubleValue;
        System.out.println("Downcasting double to float: " + smallFloatValue);  // Output: 13232.213

        // Example 1: Implicit upcasting from int to double
        int i = 100;
        double d = i;
        System.out.println("Implicit casting int to double: " + d);  // Output: 100.0

        // Example 2: Explicit downcasting from double to int
        double d1 = 10.5;
        int intFromDouble = (int) d1;  // Decimal part (.5) will be truncated
        System.out.println("Explicit casting double to int: " + intFromDouble);  // Output: 10
        
        /*
        Notes:
        	Widening is safe and automatic.

        	Narrowing requires caution because:

        	It might lead to loss of precision (e.g., decimal part removed).

        	It can cause overflow/underflow if the value exceeds the target type's limit.
        	
        	*/
    }

}
