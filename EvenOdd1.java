//Lab 3 - Q3) Java Program to Check Whether a Number Entered By User is Even or Odd. - using ternary operator

import java.util.Scanner;

public class EvenOdd1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an Integer Number: ");
        int num = sc.nextInt();

        String evenodd = (num % 2 == 0)? "Even" : "Odd";
        System.out.println(num + " is " + evenodd);

        //String evenodd = (num % 2 == 0)? num + " is Even": num + " is Odd";
        //System.out.println(evenodd);

        sc.close();
    }
}
