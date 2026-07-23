public class ThrowThrowsEx {
    public static void validAge(int age) throws IllegalArgumentException{
        if(age < 18){
            throw new IllegalArgumentException("Age must be at least 18.");
        }
        else{
            System.out.println("Valid age: "+age);
        }
    }
    public static void main(String[] args) {
        try{
            validAge(16);
        }
        catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
}
