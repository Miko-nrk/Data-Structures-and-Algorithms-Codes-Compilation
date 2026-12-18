import java.util.*;

public class EvenOdd{
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args){
        System.out.print("Enter how many elements: ");
        int n = scanner.nextInt();
        int[] numbers = new int[n];

        int[] even = new int[n];
        int[] odd = new int[n];
        int evenIndex = 0;
        int oddIndex = 0;

        for (int i = 0; i < n; i++){
            numbers[i] = scanner.nextInt();
        }

        for (int value : numbers){
            if (value % 2 == 0){
                even[evenIndex] = value;
                evenIndex++;
            }
            else{
                odd[oddIndex] = value;
                oddIndex++;
            }
        }

        System.out.println(Arrays.toString(Arrays.copyOf(even, evenIndex)));
        System.out.println(Arrays.toString(Arrays.copyOf(odd, oddIndex)));




    }

}