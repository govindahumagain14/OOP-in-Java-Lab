//Lab 6 - Q2) Java Program Using Multilevel Inheritance.
class A{
    public void methodA(){
        System.out.println("Class A Method");
    }
}
class B extends A{
    public void methodB(){
        System.out.println("Class B Method");
    }
}
class C extends B{
    public void methodC(){
        System.out.println("Class C Method");
    }
}
public class InheritanceMultilevel {
    public static void main(String[] args) {
        C cobj = new C();
        cobj.methodA();
        cobj.methodB();
        cobj.methodC();
    }
}
