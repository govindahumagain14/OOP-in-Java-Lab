//Lab 10 - Q1) Java Program Using Try and Catch.
public class TryCatchEx {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;
         try{
            int div = a/b;
            System.out.println("The result is:"+div);
         }
         catch(ArithmeticException ae){
            System.out.println("Error: Number can't be divide by 0!");
            //System.out.println("Error: "+ae.getMessage());
         }
    }
}
