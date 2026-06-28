import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите количество строк массива: ");
        int aLenght = input.nextInt();
        System.out.println("Введите количество столбцов массива: ");
        int bLenght = input.nextInt();

        int[][] mas = new int[aLenght][bLenght];

        for (int i = 0; i < aLenght; i++) {
            for (int j = 0; j < bLenght; j++) {
                mas[i][j] = (int)(Math.random() * 100) ;
            }
        }

        System.out.println("Двумерный массив: ");
        for (int i = 0; i < aLenght; i++) {
            for (int j = 0; j < bLenght; j++) {
                System.out.print(mas[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();

        // Сумма всех элементов массива
        int result = 0;
        for (int i = 0; i < aLenght; i++) {
            for (int j = 0; j < bLenght; j++) {
                result += mas[i][j];
            }
        }
        System.out.println("Сумма всех элементов массива = " + result);

    }

}