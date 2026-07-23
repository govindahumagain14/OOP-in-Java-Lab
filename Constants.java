//Lab 2 - Q5) Java Program To Illustrate Constants. (Calculate Area of Circle.)
public class Constants {
    // Class-level constant (Static Final)
    // Accessible anywhere in the class and outside if public
    public static final double PI = 3.14159;

    public static void main(String[] args) {
        // Local constant (Final)
        final int RADIUS = 10;

        // Using constants in a calculation
        double area = PI * RADIUS * RADIUS;

        System.out.println("Radius: " + RADIUS);
        System.out.println("Area of Circle: " + area);

        // Uncommenting the line below would cause a compile-time error
        // RADIUS = 20; // Error: cannot assign a value to final variable RADIUS
    }
}
