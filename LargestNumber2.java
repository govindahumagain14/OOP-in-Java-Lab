public class LargestNumber2 {
    public static void main(String[] args) {
        int n1 = 10, n2 = 20, n3 = 15;
        int largest = Math.max(Math.max(n1, n2), n3);

        System.out.println("The largest number is: " + largest);
    }
}
