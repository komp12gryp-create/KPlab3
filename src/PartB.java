import java.util.Scanner;

public class PartB {
    public static void run(Scanner scanner) {
        System.out.println("====== Частина B. Двовимірний масив ======");
        int rows = 5, cols = 3;
        int[][] m = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                m[i][j] = (i + 1) * 10 + (j + 1);
            }
        }
        System.out.println("3. Вихідний двовимірний масив:");
        printMatrix(m);

        int row1 = 1, row2 = 4;
        int[] tRow = m[row1];
        m[row1] = m[row2];
        m[row2] = tRow;
        System.out.println("5. Після обміну рядків " + row1 + " та " + row2 + ":");
        printMatrix(m);

        int col1 = 0, col2 = 2;
        for (int i = 0; i < rows; i++) {
            int tCol = m[i][col1];
            m[i][col1] = m[i][col2];
            m[i][col2] = tCol;
        }
        System.out.println("7. Після обміну стовпців " + col1 + " та " + col2 + ":");
        printMatrix(m);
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
