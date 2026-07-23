//Lab 10 - Q1) Java Program Using Try and Multiple Catch.
public class TryCatchEx1 {
    public static void main(String[] args) {
        int a = 10;
        int b = 2;
        int[] arr = {1,5,7,8,3};
         try{
            int div = a/b;
            System.out.println("The result is:"+div);
            System.out.println(arr[3]);
         }
         catch(ArithmeticException ae){
            System.out.println("Error: Number can't be divide by 0!");
            //System.out.println("Error: "+ae.getMessage());
         }
         catch(ArrayIndexOutOfBoundsException ai){
            System.out.println("Error: Accessing index with no element.");
         }
         catch(Exception e){
            System.out.println("Error: "+e.getMessage());
         }
    }
}
