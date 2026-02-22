import java.util.Scanner;

public class PartC {
    public static void run(Scanner scanner) {
        System.out.println("====== Частина C. Іррегулярний масив ======");
        int jagRows = 4, jagBase = 2;
        int[][] jag = new int[jagRows][];
        for (int i = 0; i < jagRows; i++) {
            int len = jagBase + (i % 3);
            jag[i] = new int[len];
            for (int k = 0; k < len; k++) {
                jag[i][k] = (i + 1) * 100 + (k + 1);
            }
        }
        System.out.println("4. Іррегулярний масив:");
        printMatrix(jag);
    }

    private static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.printf("%5d", val);
            }
            System.out.println();
        }
    }
}
