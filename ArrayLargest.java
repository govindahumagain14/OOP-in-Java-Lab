//Lab 4 - Q9) Java Program to Find Largest Element of an Array.
public class ArrayLargest {
    public static void main(String[] args) {
        //array
        int []num = {2, 5, 7, 8, 3, 4,12,9,22,1};
        // Assume the first element is the largest
        int max = num[0];
        
        // Loop through the array starting from the second element
        for (int i = 1; i < num.length; i++) {
            if (num[i] > max) {
                max = num[i]; // Update max if a larger element is found
            }
        }
        // Print the largest element
        System.out.println("The largest element in the array is: " + max);
    }
}
