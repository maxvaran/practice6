import java.util.Random;
import java.util.Scanner;

public class Main3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();


        System.out.print("Введіть розмір масиву: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Розмір має бути позитивним!");
            return;
        }


        int[] arr = new int[n];
        System.out.println("\nЗгенерований масив:");
        for (int i = 0; i < n; i++) {
            arr[i] = random.nextInt(100);  // 0..99
            System.out.print(arr[i] + " ");
        }
        System.out.println("\n");


        System.out.print("Значення для пошуку: ");
        int x = sc.nextInt();

        // Вводимо нове значення
        System.out.print("Нове значення: ");
        int y = sc.nextInt();


        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (arr[i] == x) {
                arr[i] = y;
                found = true;
            }
        }


        if (found) {
            System.out.println("\nЗаміна виконана! Новий масив:");
            for (int i = 0; i < n; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        } else {
            System.out.println("\nЗначення " + x + " не знайдено в масиві.");
        }

        sc.close();
    }
}