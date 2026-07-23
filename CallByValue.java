//Lab 5 - Q5) Java Program to demonstrate Call by value.
public class CallByValue {
    
    public static void increment(int number){
        number = number + 1;
        System.out.println("Value in method: " +number);
    }
    public static void main(String[] args) {
        int number = 10;
        System.out.println("Value before method call: "+number);
        increment(number); //method call
        System.out.println("Value after method call: "+number);
    }
}
