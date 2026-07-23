public class ThrowEx1 {
    public static void main(String[] args) {
        int age = 16;
        try{
            if (age < 18){
                throw new ArithmeticException("Access denied - You must be at least 18 years old.");
                // ArithmeticException ae = new ArithmeticException("Access denied - You must be at least 18 years old.");
                // throw ae;
            }
            else{
                System.out.println("Access granted - You are old enough!");
            }
        }
        catch(ArithmeticException ae){
            System.out.println(ae.getMessage());
        }
    }
}
