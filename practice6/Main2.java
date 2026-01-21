import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введіть кількість кутів багатокутника (n ≥ 3): ");
        int n = sc.nextInt();

        if (n < 3) {
            System.out.println("Багатокутник повинен мати мінімум 3 кути!");
            return;
        }

        int[] angles = new int[n];
        int sum = 0;

        System.out.println("Введіть " + n + " кутів (в градусах):");
        for (int i = 0; i < n; i++) {
            System.out.print("Кут " + (i + 1) + ": ");
            angles[i] = sc.nextInt();
            sum += angles[i];
        }


        int requiredSum = 180 * (n - 2);

        System.out.println("\nСума введених кутів: " + sum + "°");
        System.out.println("Необхідна сума для " + n + "-кутника: " + requiredSum + "°");

        if (sum == requiredSum) {
            System.out.println("Такий багатокутник може існувати.");
        } else {
            System.out.println("Такий багатокутник НЕ може існувати (сума кутів неправильна).");
        }

        sc.close();
    }
}