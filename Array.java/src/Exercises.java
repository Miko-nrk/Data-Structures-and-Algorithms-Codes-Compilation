import java.util.*;

public class Exercises {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

//        System.out.print("Enter how many elements of array: ");
//        int numElements = scanner.nextInt();
//        int[] array = new int[numElements];
//        int[] evenArray = new int[numElements];
//        int even = 0;
//        int evenSum = 0;
//
//        int[] oddArray = new int[numElements];
//        int odd = 0;
//        int oddSum = 0;
//
//        for (int i = 0; i < numElements; i++){
//            array[i] = scanner.nextInt();
//        }
//
//        for (int value : array){
//            if (value % 2 != 0){
//                oddArray[odd] = value;
//                oddSum += value;
//                odd++;
//            }
//            else{
//                evenArray[even] = value;
//                evenSum += value;
//                even++;
//            }
//        }
//
//        for (int i = 0; i < even; i++){
//            for (int j = 0; j < even - i - 1; j++){
//                if (evenArray[j] > evenArray[j + 1]){
//                    int temp = evenArray[j];
//                    evenArray[j] = evenArray[j + 1];
//                    evenArray[j + 1] = temp;
//                }
//            }
//        }
//
//        for (int i = 0; i < odd; i++){
//            for (int j = 0; j < odd - i - 1; j++){
//                if (oddArray[j] > oddArray[j + 1]){
//                    int temp = oddArray[j];
//                    oddArray[j] = oddArray[j + 1];
//                    oddArray[j + 1] = temp;
//                }
//            }
//        }
//
//        System.out.println("Even (sorted): " + Arrays.toString(Arrays.copyOf(evenArray, even)) + " sum = " + evenSum);
//        System.out.println("Odd (sorted): " + Arrays.toString(Arrays.copyOf(oddArray, odd)) + " sum = " + oddSum);

//        System.out.println("Enter the number of elements in the array: ");
//        int n = scanner.nextInt();
//
//        int[] array = new int[n];
//        boolean isPalindrome = true;
//
//        for (int i = 0; i < n; i++){
//            array[i] = scanner.nextInt();
//        }
//
//        int i = scanner.nextInt();
//        int j = scanner.nextInt();
//
//        if (i < 0 || j >= n || i > j){
//            System.out.println("Invalid");
//            return;
//        } else {
//            while (i < j) {
//                int temp = array[i];
//                array[i] = array[j];
//                array[j] = temp;
//                i++;
//                j--;
//            }
//
//            int left = 0;
//            int right = n - 1;
//
//            while (left < right) {
//                if (array[left] != array[right]) {
//                    isPalindrome = false;
//                    break;
//                }
//                left++;
//                right--;
//            }
//
//            System.out.println(Arrays.toString(array));
//            System.out.println("Palindrome: " + isPalindrome);
//        }
//
//        System.out.print("Enter how many elements in the array: ");
//        int n = scanner.nextInt();
//
//        int[] origArray = new int[n];
//        int[] copyArray = origArray.clone();
//        int[] appearOnce = new int[n];
//        int used = 0;
//        int appearOnceCount = 0;
//
//
//        for (int i = 0; i < n; i++){
//            origArray[i] = scanner.nextInt();
//        }
//
//        for (int i = 0; i < n; i++){
//            int count = 0;
//            for (int j = 0; j < n; j++){
//                if (origArray[j] == origArray[i]){
//                    count++;
//                }
//            }
//
//            if (count == 1){
//                appearOnce[appearOnceCount++] = origArray[i];
//            }
//        }
//
//
//        for (int value : origArray){
//            boolean seen = false;
//            for (int j = 0; j < used; j++){
//                if (origArray[j] == value) seen = true;
//            }
//            if (!seen){
//                origArray[used++] = value;
//            }
//        }
//
//
//
//        System.out.println("Length: " + used);
//        System.out.println(Arrays.toString(Arrays.copyOf(origArray, used)));
//        System.out.println("Appears once: " + Arrays.toString(Arrays.copyOf(appearOnce, appearOnceCount)));
//
//
//
//        System.out.print("Enter how many elements will be in the array: ");
//        int n = scanner.nextInt();
//        int[] array = new int[n];
//
//        for (int i = 0; i < n; i++){
//            array[i] = scanner.nextInt();
//        }
//
//        System.out.print("Enter k rotations: ");
//        int k = scanner.nextInt();
//        int turns = ((k % n) + n) % n;
//
//
//        for (int t = 0; t < turns; t++){
//            int last = array[n - 1];
//            for (int i = n - 1; i > 0; i--){
//                array[i] = array[i - 1];
//            }
//            array[0] = last;
//        }
//
//        System.out.println(Arrays.toString(array));

        System.out.print("Enter how many elements will be in the array: ");
        int n = scanner.nextInt();
        int[] values = new int[n];
        int[] counts = new int[n];

        for (int i = 0; i < n; i++){
            values[i] = scanner.nextInt();
        }


















    }


}



