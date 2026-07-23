//Lab 8 - Q2) Java Programs for Accessing Interface Variables.
interface Number{
    int num = 10;
}
public class InterfaceEx implements Number {
    int num = 50;
    public static void main(String[] args) {
        InterfaceEx obj = new InterfaceEx();
        System.out.println("Value of num of class: "+obj.num);
        System.out.println("Value of num of interface: "+Number.num);

    }
}
