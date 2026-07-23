//Lab 7 - Q1) Java Program Using Method Overloading.
public class MethodOverloading {
    
    void sum(int a, int b){
        int s = a + b;
        System.out.println("The sum of two numbers: "+s);
    }

    void sum(int a, int b, int c){
        int t = a + b + c;
        System.out.println("The sum of Three numbers: "+t);
    }

    public static void main(String[] args) {
        MethodOverloading mo = new MethodOverloading();
        mo.sum(2,5);
        mo.sum(5,2,3);
    }
}
