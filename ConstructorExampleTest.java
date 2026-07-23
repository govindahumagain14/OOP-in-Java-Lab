//Lab 5 - Q4) Java Program to demonstrate constructor. (Calculate Area of Rectangle)
class ConstructorExample {
    
    double length;
    double width;
    //constructor
    ConstructorExample(double l, double w){
        length = l;
        width = w;
    }
    //method
    double rectangleArea(){
        return length * width;
    }
}
public class ConstructorExampleTest {
    public static void main(String[] args) {
    ConstructorExample rect = new ConstructorExample(10.0, 5.0);
    System.out.println("Area of Rectangle: "+rect.rectangleArea());
    }
}
