import java.util.*;

public class Rotate {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args){
        System.out.print("How many elements: ");
        int n = scanner.nextInt();
        int[] array = new int[n];

        for (int i = 0; i < n; i++ ){
            array[i] = scanner.nextInt();
        }

        System.out.print("Enter rotations: ");
        int x = scanner.nextInt();
        int rotations = x % n;


        for (int t = 0; t < rotations; t++){
            int saved = array[n - 1];
            for (int i = n - 1; i > 0; i--){
                array[i] = array[i - 1];
            }
            array[0] = saved;
        }

        System.out.println(Arrays.toString(array));



    }
}
