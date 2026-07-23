//Lab 3 - Q3) Java Program to Check Whether a Number Entered By User is Even or Odd. - using if...else statement

import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an Integer Number: ");
        int num = sc.nextInt();

        if (num % 2 == 0){
            System.out.println(num + " is Even");
        }
        else{
            System.out.println(num + " is Odd");
        }
        sc.close();
    }
}
