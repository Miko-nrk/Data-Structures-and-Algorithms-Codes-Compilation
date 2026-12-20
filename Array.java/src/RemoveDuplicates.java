import java.util.*;

public class RemoveDuplicates {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args){

        System.out.print("How many elements: ");
        int n = scanner.nextInt();
        int[] array = new int[n];
        int[] unique = new int[n];
        int used = 0;

        for (int i = 0; i < n; i++){
            array[i] = scanner.nextInt();
        }

        for (int value : array){
            boolean seen = false;
            for (int j = 0; j < used; j++){
                if (unique[j] == value) seen = true;
            }
            if (!seen){
                unique[used++] = value;
            }
        }

        System.out.println(Arrays.toString(Arrays.copyOf(unique, used)));


    }
}
