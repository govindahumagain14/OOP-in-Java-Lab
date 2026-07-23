//Lab 3 - Q5) Java Program to Find the Largest Among Three Numbers. - using nested if..else statement
public class LargestNumber1 {
    public static void main(String[] args) {
        int n1 = 5, n2 = 3, n3 = 2;

        if(n1 >= n2) {
            if(n1 >= n3)
                System.out.println(n1 + " is the largest number.");
            else
                System.out.println(n3 + " is the largest number.");
        } else {
            if(n2 >= n3)
                System.out.println(n2 + " is the largest number.");
            else
                System.out.println(n3 + " is the largest number.");
        }
    }
}
