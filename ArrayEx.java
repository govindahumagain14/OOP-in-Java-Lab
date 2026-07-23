//Lab 4 - Q7) Java Program to Print an Array using for and foreach loop.
public class ArrayEx {
    public static void main(String[] args) {
        int[] arr = {12 ,14, 25, 49, 89}; //array
        //print array using for loop
        System.out.println("Print array using for loop");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        //print array using foreach loop
        System.out.println("\nprint array using foreach loop");
        for (int x : arr){
            System.out.print(x + " ");
        }
    }
}
