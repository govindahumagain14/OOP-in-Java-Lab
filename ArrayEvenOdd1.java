import java.util.Scanner;

public class ArrayEvenOdd1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //for array size
        System.out.print("Enter the number of elements in the array: ");
        int size = sc.nextInt();
        int[] numbers = new int[size]; //Declare an array
        int evenSum = 0;
        int oddSum = 0;
        // Accept array elements from user
        System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            numbers[i] = sc.nextInt();
        }
        //using foreach loop
        for (int num : numbers) {
            if (num % 2 == 0) {
                evenSum += num; //even numbers
            } else {
                oddSum += num;  //odd numbers
            }
        }
        
        System.out.println("Sum of all even elements: " + evenSum);
        System.out.println("Sum of all odd elements: " + oddSum);
        
        sc.close();
    }
}
