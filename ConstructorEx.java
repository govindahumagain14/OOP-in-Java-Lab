//Lab 5 - Q4) Java Program to demonstrate constructor. (Calculate Area of Rectangle)
public class ConstructorEx {
    
    double length;
    double width;
    //constructor
    ConstructorEx(double l, double w){
        length = l;
        width = w;
    }
    //method
    double rectangleArea(){
        return length * width;
    }
}
