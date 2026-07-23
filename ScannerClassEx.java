//Lab 1 - Q6) Java Program to Get Input of Different Datatypes from the User. (Using Scanner Class).
import java.util.Scanner;

public class ScannerClassEx {
       public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine(); 
        //String s1 = sc.next();
        System.out.println("You entered string " + s1);

        int a = sc.nextInt();
        System.out.println("You entered integer " + a);

        float b = sc.nextFloat();
        System.out.println("You entered float " + b);

        sc.close();
    }
}
