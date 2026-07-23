//Lab 6 - Q1) Java Program Using Single Inheritance.
class A{
    public void methodA(){
        System.out.println("Base Class Method");
    }
}
class B extends A{
    public void methodB(){
        System.out.println("Derived Class Method");
    }
}
public class InheritanceSingle
{
    public static void main(String[] args) {
        B bobj = new B();
        bobj.methodA();
        bobj.methodB();
    }
}
