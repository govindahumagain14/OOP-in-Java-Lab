// Lab 4 - Q1) Java Program to Display numbers from 1 to N (Natural Numbers) using for loop, while loop and do-while loop. (Ask user to input N Value)
import java.util.Scanner;

public class NaturalNumbers{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        //for loop
        System.out.println("Natural Numbers using for loop");
        for(int i = 1; i <= n; i++){
            System.out.print(i + " ");
        }
        //while loop
        System.out.println("\nNatural Numbers using while loop");
        int j = 1;
        while (j <= n) {
            System.out.print(j + " ");
            j++;
        }
        //do-while loop
        System.out.println("\nNatural Numbers using do-while loop");
        int k = 1;
        do {
            System.out.print(k + " ");
            k++;
        }while (k <= n);

        sc.close();
    }
}