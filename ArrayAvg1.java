    //Lab 4 - Q8) Java Program to Calculate Sum and Average of elements of an Array. - (Ask User to input array elements)

import java.util.Scanner;

public class ArrayAvg1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of an array: ");
        int size = sc.nextInt();
        int number[] = new int[size];
        System.out.println("Enter array Elements");
        for(int i = 0; i < size; i++){
            number[i] = sc.nextInt();
        }
        int sum = 0;
        for (int x : number){
            sum += x;
        }
        System.out.println("The sum of elements in an array is: " +sum);
        int avg = sum/number.length;
        System.out.println("The average of elements in an array is: " +avg);
        sc.close();;
    }
}
