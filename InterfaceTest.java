//Lab 8 - Q1) Java Program for Extending Interfaces and Implementing Interfaces.
interface Hello{
    void methodA();
}
interface Hi extends Hello{
    void methodB();
}
class Namaskar implements Hi{
    public void methodA(){
        System.out.println("This is methodA");
    }
    public void methodB(){
        System.out.println("This is methodB");
    }
}
public class InterfaceTest {
    public static void main(String[] args) {
        Namaskar nobj = new Namaskar();
        nobj.methodA();
        nobj.methodB();
    }
}
