import java.util.Arrays;
import java.util.Scanner;

public class PartA {
    public static void run(Scanner scanner) {
        System.out.println("====== Частина A. Одновимірний масив ======");
        int n = 11, a = 4, b = 9;
        int[] x = new int[n];
        for (int i = 0; i < n; i++) {
            x[i] = a * i - b;
        }
        System.out.println("3. Вихідний масив: " + Arrays.toString(x));

        int min = x[0], max = x[0], sum = 0;
        for (int val : x) {
            if (val < min)
                min = val;
            if (val > max)
                max = val;
            sum += val;
        }
        System.out.println("4. Мінімальний елемент: " + min);
        System.out.println("   Максимальний елемент: " + max);
        System.out.println("   Сума елементів: " + sum);

        Arrays.sort(x);
        System.out.println("5. Відсортований масив: " + Arrays.toString(x));

        int i1 = 2, i2 = 8;
        int temp = x[i1];
        x[i1] = x[i2];
        x[i2] = temp;
        System.out.println("6. Після обміну елементів x[" + i1 + "] та x[" + i2 + "]: " + Arrays.toString(x));

        int threshold = 5;
        int count = 0;
        for (int val : x) {
            if (val >= threshold)
                count++;
        }
        int[] compressed = new int[count];
        int idx = 0;
        for (int val : x) {
            if (val >= threshold) {
                compressed[idx++] = val;
            }
        }
        x = compressed;
        System.out.println("7. Після стиснення (видалення < " + threshold + "): " + Arrays.toString(x));

        int[] copyAssign = x;
        int[] copyClone = x.clone();
        int[] copyOf = Arrays.copyOf(x, x.length);
        int[] copySystem = new int[x.length];
        System.arraycopy(x, 0, copySystem, 0, x.length);

        System.out.println("8. Демонстрація копіювання:");
        System.out.println(
                "   Присвоєння рівне? " + Arrays.equals(x, copyAssign) + " (посилання: " + (x == copyAssign) + ")");
        System.out
                .println("   clone() рівне? " + Arrays.equals(x, copyClone) + " (посилання: " + (x == copyClone) + ")");
        System.out.println(
                "   Arrays.copyOf() рівне? " + Arrays.equals(x, copyOf) + " (посилання: " + (x == copyOf) + ")");
        System.out.println("   System.arraycopy() рівне? " + Arrays.equals(x, copySystem) + " (посилання: "
                + (x == copySystem) + ")");
    }
}
