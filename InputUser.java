//Lab 1 - Q3) Java Program to Print an Integer (Entered by the User).
import java.util.Scanner;

public class InputUser {
        public static void main(String[] args) {

        // Creates a sc instance which takes input from standard input - keyboard
        //Create Scanner object
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a number: ");

        // nextInt() reads the next integer from the keyboard
        int number = sc.nextInt();

        // println() prints the following line to the output screen
        System.out.println("You entered: " + number);
        
        // Close the scanner
        sc.close();
    }
}
