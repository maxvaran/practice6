import java.util.Scanner;

public class Main4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Таблиця значень sin(x) для кутів від 0° до 90° (крок 1°)");
        System.out.println("Значення виведено з точністю до 4 знаків після коми\n");

        int countInRow = 0;

        for (int degrees = 0; degrees <= 90; degrees++) {
            double radians = Math.toRadians(degrees);
            double sinValue = Math.sin(radians);


            System.out.printf("%6.4f ", sinValue);

            countInRow++;


            if (countInRow == 10) {
                System.out.println();
                countInRow = 0;
            }
        }


        if (countInRow != 0) {
            System.out.println();
        }

        System.out.println("\nГотово! (всього 91 значення)");

        sc.close();
    }
}