import java.util.*;
public class Hi{
    public static void calc(int a, int b) throws ArithmeticException{
        if(b>0){
            int div = a/b;
            System.out.println(div);
        }
        else{
            throw new ArithmeticException("There is an error!");
        }
        
    }
    public static void main(String[] args) {
        try{
            calc(10,0);
        }
        catch (ArithmeticException ae){
            System.out.println(ae.getMessage());
        }
    }
}