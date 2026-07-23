//Lab 4 - Q3) Java Program to Find Factorial of a Number entered by user.

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number: ");
        int n = sc.nextInt();
        int fact = 1;
        for (int i = 1; i <= n; i++) {
        //for (int i = n; i >= 1; i--){
            fact *= i;
        }
        System.out.println("The Factorial of " + n + " is : " +fact);
        sc.close();
    }
}
