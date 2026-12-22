import java.util.Arrays;
import java.util.Scanner;

public class MatrixOperations {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args){
        int[][] matrix = new int[3][3];
        int[][] matrixB = new int[3][3];
        int[][] sumMatrix = new int[3][3];

        System.out.print("Enter elements of 3x3 matrix: ");

        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++){
                matrix[i][j] = scanner.nextInt();

            }
            System.out.println(Arrays.toString(matrix[i]));
        }

        System.out.print("Enter elements of 3x3 matrix: ");

        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++){
                matrixB[i][j] = scanner.nextInt();

            }
            System.out.println(Arrays.toString(matrixB[i]));
        }

        for (int r = 0; r < 3; r++){
            for (int c = 0; c < 3; c++){
                sumMatrix[r][c] = matrix[r][c] + matrixB[r][c];
            }
            System.out.println(Arrays.toString(sumMatrix[r]));
        }


    }
}
