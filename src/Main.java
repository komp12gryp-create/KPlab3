import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== LAB 3 =====");
            System.out.println("1 - Частина A. Одновимірний масив");
            System.out.println("2 - Частина B. Двовимірний масив");
            System.out.println("3 - Частина C. Іррегулярний масив");
            System.out.println("4 - Частина D. Масив об’єктів");
            System.out.println("0 - Вихід");

            choice = readIntInRange(scanner, "Введіть номер завдання: ", 0, 4);
            System.out.println();

            switch (choice) {
                case 1:
                    PartA.run(scanner);
                    break;
                case 2:
                    PartB.run(scanner);
                    break;
                case 3:
                    PartC.run(scanner);
                    break;
                case 4:
                    PartD.run(scanner);
                    break;
                case 0:
                    System.out.println("Програму завершено.");
                    break;
                default:
                    System.out.println("Помилка: некоректний пункт меню.");
                    break;
            }
        } while (choice != 0);

        scanner.close();
    }

    private static int readIntInRange(Scanner scanner, String prompt, int min, int max) {
        int value;
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                value = scanner.nextInt();
                if (value >= min && value <= max) {
                    break;
                } else {
                    System.out.println("Помилка: число повинно бути в діапазоні від " + min + " до " + max + ".");
                }
            } else {
                System.out.println("Помилка: введено не число.");
                scanner.next(); // clear incorrect input
            }
        }
        return value;
    }
}
