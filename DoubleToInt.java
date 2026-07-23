//Lab 2 - Java Program to Convert double to int using Typecasting.
public class DoubleToInt {
    public static void main(String[] args) {
       
        // create double variables
        double a = 15.56d;
        double b = 43.12d;

        // convert double into int using typecasting
        int c = (int) a;
        int d = (int) b;

        //int c = (int)Math.round(a);
        //int d = (int) Math.round(b);

        System.out.println(c);
        System.out.println(d);
    }
 }
