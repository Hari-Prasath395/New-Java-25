package day5;

public class WhileVsDoWhile {

    public static void main(String[] args) {
        // Demonstrating the difference between while and do-while loops

        int i = 10;

        // The while loop checks the condition before executing the block.
        // Since i = 10 and the condition i <= 5 is false, the loop body will not execute.
        while (i <= 5) {
            System.out.println(i); 
            i++;
        }

        int j = 10;

        // The do-while loop executes the block first and then checks the condition.
        // So, even though j = 10 and j <= 5 is false, the loop body will execute once.
        do {
            System.out.println(j); // prints 10
            j++;
        } while (j <= 5); // condition is false after first execution, so it runs only once
    }

}
