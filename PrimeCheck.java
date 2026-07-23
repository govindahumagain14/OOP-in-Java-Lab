//Q) Java Program to check whether a number is prime number or not.
import java.util.Scanner;
public class PrimeCheck {
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int num=sc.nextInt();
        int count = 0;
        if (num <= 1){
            System.out.print(num + "is Not Prime Number.");
        }
        else {
            for(int i = 1; i <= num; i++){
                if(num % i == 0){
                    count++;
                }
            }
            if(count==2)
                System.out.print(num + " is Prime Number.");
            else
                System.out.print(num + " is Not Prime Number.");
      }
      sc.close();
   }
}
