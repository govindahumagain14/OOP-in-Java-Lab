//Lab 7 - Q2) Java Program Using Method Overriding.
class First{
    void eat(){
        System.out.println("I can eat");
    }
}
class Second extends First{
    @Override //annotation in Java
    void eat(){
        System.out.println("I eat Apple");
    }
}
public class MethodOverriding {
    public static void main(String[] args) {
        Second s = new Second();
        s.eat();
    }
}
