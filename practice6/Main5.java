import java.util.Random;
import java.util.Scanner;

public class Main5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Вводимо розмір масиву
        System.out.print("Введіть розмір масиву: ");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("Для перевірки зростання/спадання потрібно мінімум 2 елементи!");
            return;
        }


        int[] arr = new int[n];
        Random random = new Random();

        System.out.println("Згенерований масив:");
        for (int i = 0; i < n; i++) {
            arr[i] = random.nextInt(100);
            System.out.print(arr[i] + "  ");
        }
        System.out.println("\n");


        boolean isIncreasing = true;
        boolean isDecreasing = true;

        for (int i = 1; i < n; i++) {
            if (arr[i] <= arr[i - 1]) {
                isIncreasing = false;
            }
            if (arr[i] >= arr[i - 1]) {
                isDecreasing = false;
            }
        }


        if (isIncreasing) {
            System.out.println("Масив строго зростає.");
        } else if (isDecreasing) {
            System.out.println("Масив строго спадає.");
        } else {
            System.out.println("Масив не впорядкований (ні зростає, ні спадає строго).");
        }

        sc.close();
    }
}