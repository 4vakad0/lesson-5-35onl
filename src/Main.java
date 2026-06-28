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

        char[][] mas = new char[aLenght][bLenght];
        char white = 'W';
        char black = 'B';
        for (int i = 0; i < aLenght; i++) {
            for (int j = 0; j < bLenght; j++) {
                if((i + j) % 2 == 0) {
                    mas[i][j] = white;
                }else  {
                    mas[i][j] = black;
                }



            }
        }


        System.out.println("Двумерный массив c " + aLenght + " строками и " + bLenght + " столбцами: ");
        for (int i = 0; i < aLenght; i++) {
            for (int j = 0; j < bLenght; j++) {
                System.out.print(mas[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();

    }

}