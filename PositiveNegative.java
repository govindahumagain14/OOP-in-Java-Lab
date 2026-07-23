//Lab 3 - Q4) Java Program to Check Whether a Number Entered By User Is Positive, Negative or Zero using if...else if statement.

import java.util.Scanner;

public class PositiveNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an Integer Number: ");
        int num = sc.nextInt();

        // true if number is less than 0
        if (num < 0){
            System.out.println(num + " is a negative number.");
        }
        // true if number is greater than 0
        else if ( num > 0){
            System.out.println(num + " is a positive number.");
        }
        // if both test expression is evaluated to false
        else{
            System.out.println(num + " is Zero(0).");
        }

        sc.close();
    }
}
