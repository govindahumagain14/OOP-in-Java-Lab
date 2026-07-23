//Lab 4 - Q2) Java Program to Calculate the Sum of N Natural Numbers. 
import java.util.Scanner;

public class SumNaturalNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int sum = 0;
        for(int i = 1; i <= n; i++){
            sum += i; 
        }
        System.out.println("The sum of " + n + " Natural Number is: " +sum);
        sc.close();
    }
}
