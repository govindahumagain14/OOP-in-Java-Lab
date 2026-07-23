class COAdd {
    public int add(int num1, int num2){
        return num1 + num2;
    }
}
public class ClassObjectAdd {
    public static void main(String[] args) {
    COAdd coobj = new COAdd();
    int result = coobj.add(15,20);
    System.out.println("Addition is: "+result);
    }
}
