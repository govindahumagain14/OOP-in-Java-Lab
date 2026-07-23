//Lab 4 - Q8) Java Program to Calculate Sum and Average of elements of an Array.
public class ArrayAvg {
    public static void main(String[] args) {
        int number[] = {1, 2, 3, 4, 5};//array
        int sum = 0;
        for (int x : number){
            sum += x;
        }
        System.out.println("The sum of elements in an array is: " +sum);
        int avg = sum/number.length;
        System.out.println("The average of elements in an array is: " +avg);
    }
}
