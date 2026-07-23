//Lab 3 - Q7) Java Program to Swap Two Numbers - Without Using Temporary Variable i.e., Using Arithmetic (Sum and Difference)
public class SwapNumbers1 {
    public static void main(String[] args) {
        int a = 5, b = 10;
        System.out.println("--Before swap--");
        System.out.println("First number = " + a);
        System.out.println("Second number = " + b);

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("--After swap--");
        System.out.println("First number = " + a);
        System.out.println("Second number = " + b);
    }
}
