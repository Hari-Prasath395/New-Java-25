package day19;

public class ThrowKeyword {
    
    int num;

    void checksum() {
        if (num < 1) {
            throw new ArithmeticException("Number is negative or zero, cannot calculate square");
        } else {
            System.out.println("Square: " + (num * num));
        }
    }

    public static void main(String[] args) {
        ThrowKeyword obj = new ThrowKeyword();
        
        obj.num = -1;  // You can assign any value here (e.g., try 0 or -2 to test exception)

        try {
            obj.checksum();
        } catch (ArithmeticException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}
