import java.util.Scanner;
import java.util.Arrays;

public class CountFrequency {

    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args){
        System.out.print("Enter how many elements will be in the array: ");
        int n = scanner.nextInt();
        int[] array = new int[n];
        boolean[] counted = new boolean[n];

        for (int i = 0; i < n; i++){
            array[i] = scanner.nextInt();
        }

        for (int i = 0; i < n; i++){
            if (counted[i]) continue;
            int count = 0;

            for (int j = 0; j < n; j++){
                if (array[j] != array[i]) continue;
                count++;
                counted[j] = true;
            }

            System.out.println(array[i] + " -> " + count);
        }


    }
}
