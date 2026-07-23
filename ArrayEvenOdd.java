//Lab 4 - Q10) Java Program to Find sum of all even and odd elements of an array. (Ask User to input array elements)
public class ArrayEvenOdd {
    public static void main(String[] args) {
        int numbers[] = {1, 2, 3, 4, 5, 6};
        int evenSum = 0;
        int oddSum = 0;
        for(int i = 0; i < numbers.length; i++){
            if (numbers[i] % 2 == 0){
                evenSum += numbers[i];
            }
            else{
                oddSum += numbers[i];
            }
        }
        System.out.println("Sum of all even elements: " +evenSum);
        System.out.println("Sum of all odd elements: " +oddSum);

    }
}


