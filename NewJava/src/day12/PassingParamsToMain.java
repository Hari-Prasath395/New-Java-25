package day12;

public class PassingParamsToMain {

    public static void main(String[] a) {
        // The main() method in Java takes a String array as an argument.
        // This allows passing multiple command-line arguments during runtime.

        // The parameter name `a` is just a variable name.
        // By convention, it is usually named `args`, but any valid identifier can be used.

        // Command-line arguments are passed when running the program using:
        // - Command Prompt/Terminal: `java PassingParamsToMain arg1 arg2 arg3`
        // - Eclipse/IDE: Run → Run Configurations → Arguments → Program Arguments

        // Iterating over the array and printing each argument passed to the main() method
    	
        for (String s : a) {
            System.out.println(s);
        }

        // Printing the total number of arguments received
        System.out.println("Total number of command-line arguments: " + a.length);
    }
}
