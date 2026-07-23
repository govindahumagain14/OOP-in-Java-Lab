//Lab 4 - Q6) Java Program to Demonstrate method. (Print "Hello Java Programmer" using method)
public class MethodEx {
    //static method
    public static void printMessage(){
        System.out.println("Hello Java Programmer");
    }
    //instance method
    public void printMessage1(){
        System.out.println("Hello Java Programmer");
    }
    public static void main(String[] args) {
        printMessage(); //MethodEx.printMessage(); //Calling static method
        
        MethodEx obj = new MethodEx();
        obj.printMessage1(); //Calling instance method
    
    }
}
