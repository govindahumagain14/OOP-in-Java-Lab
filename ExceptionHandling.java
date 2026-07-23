public class ExceptionHandling{
    static void check(int age) throws IllegalArgumentException{
        if (age < 18){
            throw new IllegalArgumentException("Not eligible to vote");
        }
    }
    public static void main(String[] args) {
        try{
            check(16); //check(22);
            System.out.println("Hello from Try Block");
        }
        catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println("This is Finally Block.");
        }
    }
}