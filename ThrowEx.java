public class ThrowEx {
    public static void main(String[] args) {
        try{
            int a = 10;
            int b = 0;
            if (b == 0){
                //throw new ArithmeticException("Cannot divide by 0!!!");
                ArithmeticException ae = new ArithmeticException("Cannot divide by 0!!!");
                throw ae;
            }
            else{
                System.out.println("Result: "+a/b);
            }
        }
        catch(ArithmeticException ae){
            System.out.println(ae.getMessage());
        }
    }
}
