import java.io.*;
import java.util.InputMismatchException;
import java.util.Objects;
import java.util.Scanner;

public class Menu extends Condition{

    public static void start(){
        mainMenu();
    }

    private static Array array;
    private static Line line;

    private static void mainMenu(){
        int choice = -1;
        String exit = "exit";
        do{
            try {
                System.out.println("Главное меню");
                System.out.println("1 - Работа с массивом");
                System.out.println("2 - Работа со строкой");
                System.out.println("0 - Выход");
                System.out.print("Введите пункт меню: ");

                choice = readChoice();

                switch (choice){
                    case 1:
                        arrayMenu();
                        break;
                    case 2:
                        lineMenu();
                        break;
                    case 0:
                        System.exit(0);
                    default:
                        System.out.println("Нет такого пункта меню\n");
                }
            } catch (Exception e){
                System.out.println("Произошла ошибка. Попробуйте снова\n");
            }
        }
        while(choice != 0);
    }
    private static void arrayMenu(){
        int choice = -1;
        String exit = "exit";
        String userInput;
        Scanner scannerExit = new Scanner(System.in);
        do{
            try {
                System.out.println("Меню c массивом");
                System.out.println("1 - Создать новый массив");
                System.out.println("2 - Вывести массив");
                System.out.println("3 - Сохранить массив в текстовый файл");
                System.out.println("4 - Сохранить массив в бинарный файл");
                System.out.println("5 - Проверить упорядочность массива");
                System.out.println("6 - Подсчить число положительных, отрицательных, чётных и нечётных элементов массива");
                System.out.println("7 - Найти разность максимального и минимального элемента масива");
                System.out.println("0 - Назад");
                System.out.print("Введите пункт меню: ");

                choice = readChoice();

                switch (choice) {
                    case 1:
                        inputMenuArray();
                        break;
                    case 2:
                        System.out.println(array.nPrintArray() + "\n");
                        break;
                    case 3:
                        while (true) {
                            System.out.println("Нажмите enter для продолжения или exit для выходы из подпункта");
                            userInput = scannerExit.nextLine().trim();

                            if (userInput.equalsIgnoreCase(exit)) {
                                return;
                            } else if (userInput.isEmpty()) {
                                break;
                            } else {
                                System.out.println("Неверный ввод. Пожалуйста, нажмите enter или введите exit");
                            }
                        }

                        Scanner scannerTxTFileName = new Scanner(System.in);
                        arrTotxtFile(array.getArray(), scannerTxTFileName);
                        break;
                    case 4:
                        while (true) {
                            System.out.println("Нажмите enter для продолжения или введите exit для выходы из подпункта");
                            userInput = scannerExit.nextLine().trim();

                            if (userInput.equalsIgnoreCase(exit)) {
                                return;
                            } else if (userInput.isEmpty()) {
                                break;
                            } else {
                                System.out.println("Неверный ввод. Пожалуйста, нажмите enter или введите exit");
                            }
                        }

                        Scanner scannerBinFileName = new Scanner(System.in);
                        arrToBinFile(array.getArray(), scannerBinFileName);
                        break;
                    case 5:
                        System.out.println(array.printResult1() + "\n");
                        break;
                    case 6:
                        System.out.println(array.printResult2() + "\n");
                        break;
                    case 7:
                        System.out.println(array.printResult3() + "\n");
                        break;
                    case 0:
                        mainMenu();
                        break;
                    default:
                        System.out.println("Нет такого пункта меню\n");
                }
            } catch (NullPointerException ex){
                System.out.println("Инициализируй массив\n");
                }
        }
        while(choice != 0);
    }

    private static void inputMenuArray(){
        int choice = -1;
        String exit = "exit";
        String userInput;
        Scanner scannerExit = new Scanner(System.in);
        do{
            System.out.println("Меню ввода массива");
            System.out.println("1 - Заполнить случайными элементами");
            System.out.println("2 - Прочитать текстовый файл");
            System.out.println("3 - Прочитать бинарный файл");
            System.out.println("4 - Ввести в вручную");
            System.out.println("0 - Назад");
            System.out.print("Введите пункт меню: ");
            choice = readChoice();
            switch (choice){
                case 1:
                    array = new Array();
                    System.out.println("Массив успешно заполнен элементами\n");
                    arrayMenu();
                    break;
                case 2:
                    while (true) {
                        System.out.println("Нажмите enter для продолжения или введите exit для выходы из подпункта");
                        userInput = scannerExit.nextLine().trim();

                        if (userInput.equalsIgnoreCase(exit)) {
                            return;
                        } else if (userInput.isEmpty()) {
                            break;
                        } else {
                            System.out.println("Неверный ввод. Пожалуйста, нажмите enter или введите exit");
                        }
                    }

                    Scanner scannerTxTFileName = new Scanner(System.in);
                    int[] readedTxtFileArray = arrFromtxtFile(scannerTxTFileName);
                    array = new Array(readedTxtFileArray);
                    System.out.println("Файл успешно прочитан\n");
                    arrayMenu();
                    break;
                case 3:
                    while (true) {
                        System.out.println("Нажмите enter для продолжения или введите exit для выходы из подпункта");
                        userInput = scannerExit.nextLine().trim();

                        if (userInput.equalsIgnoreCase(exit)) {
                            return;
                        } else if (userInput.isEmpty()) {
                            break;
                        } else {
                            System.out.println("Неверный ввод. Пожалуйста, нажмите enter или введите exit");
                        }
                    }

                    Scanner scannerBinFileName = new Scanner(System.in);
                    int[] readedBinFileArray = arrFromBinFile(scannerBinFileName);
                    array = new Array(readedBinFileArray);
                    arrayMenu();
                    break;
                case 4:
                    while (true) {
                        System.out.println("Нажмите enter для продолжения или введите exit для выходы из подпункта");
                        userInput = scannerExit.nextLine().trim();

                        if (userInput.equalsIgnoreCase(exit)) {
                            return;
                        } else if (userInput.isEmpty()) {
                            break;
                        } else {
                            System.out.println("Неверный ввод. Пожалуйста, нажмите enter или введите exit");
                        }
                    }

                    Scanner scannerlengthArray = new Scanner(System.in);
                    System.out.print("Введите размер массива: ");
                    int lengthArray = scannerlengthArray.nextInt();
                    array = new Array(lengthArray);
                    arrayMenu();
                    break;
                case 0:
                    arrayMenu();
                    break;
                default:
                    System.out.println("Нет такого пункта меню\n");
            }
        }
        while(choice != 0);
    }

    private static void lineMenu(){
        int choice = -1;
        String exit = "exit";
        String userInput;
        Scanner scannerExit = new Scanner(System.in);
        do{
            try {
                System.out.println("Меню со строкой");
                System.out.println("1 - Создание строки");
                System.out.println("2 - Вывести строку");
                System.out.println("3 - Сохранить в текстовый файл");
                System.out.println("4 - Вывести все слова из предложения в список");
                System.out.println("5 - Найти слова, в которых совпадают первая и последняя буквы");
                System.out.println("0 - Назад");
                System.out.print("Введите пункт меню: ");
                choice = readChoice();
                switch (choice) {
                    case 1:
                        inputLineMenu();
                        break;
                    case 2:
                        System.out.println(line.resprintLine());
                        break;
                    case 3:
                        while (true) {
                            System.out.println("Нажмите enter для продолжения или введите exit для выходы из подпункта");
                            userInput = scannerExit.nextLine().trim();

                            if (userInput.equalsIgnoreCase(exit)) {
                                return;
                            } else if (userInput.isEmpty()) {
                                break;
                            } else {
                                System.out.println("Неверный ввод. Пожалуйста, нажмите enter или введите exit");
                            }
                        }

                        Scanner scannerTxtFileName = new Scanner(System.in);
                        lineTotxtFile(line.getLine(), scannerTxtFileName);
                        break;
                    case 4:
                        System.out.println(line.printAddList() + "\n");
                        break;
                    case 5:
                        System.out.println(line.printResult4() + "\n");
                    case 0:
                        mainMenu();
                        break;
                    default:
                        System.out.println("Нет такого пункта меню\n");
                }
            } catch (NullPointerException ex){
                System.out.println("Инициализируй строку\n");
            }
        }while (choice != 0);
    }

    private static void inputLineMenu(){
        int choice = -1;
        String exit = "exit";
        String userInput;
        Scanner scannerExit = new Scanner(System.in);
        do{
            System.out.println("Создание строки");
            System.out.println("1 - Ручной ввод");
            System.out.println("2 - Прочитать текстовый файл");
            System.out.println("0 - Назад");
            System.out.print("Введите пункт меню: ");
            choice = readChoice();

            switch (choice){
                case 1:
                    System.out.print("Введие строку: ");
                    Scanner scannerLine = new Scanner(System.in);
                    String str = scannerLine.nextLine();
                    line = new Line(str);
                    lineMenu();
                    break;
                case 2:
                    while (true) {
                        System.out.println("Нажмите enter для продолжения или введите exit для выходы из подпункта");
                        userInput = scannerExit.nextLine().trim();

                        if (userInput.equalsIgnoreCase(exit)) {
                            return;
                        } else if (userInput.isEmpty()) {
                            break;
                        } else {
                            System.out.println("Неверный ввод. Пожалуйста, нажмите enter или введите exit");
                        }
                    }

                    Scanner scannerTxTFileName = new Scanner(System.in);
                    String readedTxtFileLine = lineFromtxtFile(scannerTxTFileName);
                    line = new Line(readedTxtFileLine);
                    lineMenu();
                    break;
                case 0:
                    lineMenu();
                    break;
                default:
                    System.out.println("Нет такого пункта меню\n");
            }
        }while (choice != 0);
    }
}
