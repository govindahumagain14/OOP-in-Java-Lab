//Lab 5 - Q1) Java Program to add two numbers using class and object.
public class ClassObject {
    public int add(int num1, int num2){
        return num1 + num2;
    }
    public static void main(String[] args) {
        ClassObject co = new ClassObject();
        int result = co.add(5,10);
        System.out.println("Addition is: "+result);
    }
}
