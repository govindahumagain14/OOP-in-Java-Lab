//Lab 9 - Q1) Java Program Using Pre-defined Package (Built-in Packages).
import java.util.Scanner;
import java.lang.String;

public class PackagesBuiltIn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your first name: ");
        String str = sc.next();
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        System.out.println("Your name is: "+str);
        System.out.println("Number you entered is: "+num);
        sc.close();
    }

}
