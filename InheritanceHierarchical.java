//Lab 6 - Q3) Java Program Using Hierarchical Inheritance.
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
class C extends A{
    public void methodC(){
        System.out.println("Class C Method");
    }
}
class D extends A{

}
public class InheritanceHierarchical {
    public static void main(String[] args) {
        B bobj = new B();
        C cobj = new C();
        D dobj = new D();
        bobj.methodA();
        cobj.methodA();
        dobj.methodA();
    }
}
