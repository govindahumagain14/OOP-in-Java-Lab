//Lab 3 - Q1) Java Program To Demonstrate Arithmetic, Relational, Logical, and Assignment Operators.
public class AllOperators {
    public static void main(String[] args) {
        int a = 10, b = 5;
        boolean x = true, y = false;

        // Arithmetic (+, -, *, /, %)
        System.out.println("a + b = " + (a + b));
        // Relational (==, !=, >, <)
        System.out.println("a > b: " + (a > b));
        // Logical (&&, ||)
        System.out.println("x && y: " + (x && y));
        // Assignment (=, +=, *=)
        int c = 10; c += 5; //c = c + 5;
        System.out.println("c += 5: " + c);
        // Unary(Increment and Decrement) (++, --)
        // System.out.println("Post-inc: " + (a++));
        // // Ternary (condition ? v1 : v2)
        // System.out.println("Min: " + ((a < b) ? a : b));
    }
}
