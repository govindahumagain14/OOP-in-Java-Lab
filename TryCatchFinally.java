//Lab 10 - Q2) Java Program Using Try, catch and finally.
public class TryCatchFinally {
    public static void main(String[] args) {
        try{
            int div = 10/5;
            System.out.println(div);
        }
        catch(Exception e){
            System.out.println("Division by 0!");
        }
        finally{
            System.out.println("Hello Users!!! This is finally block.");
        }
    }
}
