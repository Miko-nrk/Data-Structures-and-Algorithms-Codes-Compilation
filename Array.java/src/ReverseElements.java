import java.util.*;

public class ReverseElements {
    static Scanner scanner = new Scanner (System.in);

    public static void main(String[] args){
        System.out.print("Enter how many elements: ");
        int n = scanner.nextInt();
        int[] numbers = new int[n];

        for (int i = 0; i < n; i++) {
            numbers[i] = scanner.nextInt();
        }

        int left = 0;
        int right = n - 1;

        while(left < right){
            int saved = numbers[left];
            numbers[left] = numbers[right];
            numbers[right] = saved;
            left++;
            right--;
        }

        System.out.println("Reversed: " + Arrays.toString(numbers));
    }
}
