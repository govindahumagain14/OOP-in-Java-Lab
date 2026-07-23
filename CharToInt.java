//Lab 2 - Q4) Java Program to convert char type variables to int and Vice Versa.
public class CharToInt {
    public static void main(String[] args) {
        /*Convert char to int */
        // create char variable
        char ch = 'a';

        // convert char variables to int
        // ASCII value of characters is assigned
        int num = ch;

        System.out.println(num);

        /*Convert int to char */
        int number = 98;
        char c = (char) number;
        System.out.println(c);

    }
}
