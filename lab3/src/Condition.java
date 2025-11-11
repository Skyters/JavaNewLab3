import java.io.*;
import java.util.Arrays;
import java.util.Scanner;

public class Condition {

    protected static int readChoice(){ // Проверка на правильность ввода значений меню
        Scanner scanner = new Scanner(System.in);
        int readed = -1;

        try{
            readed = Integer.parseInt(scanner.nextLine());
        }
        catch (NumberFormatException ex){
            System.out.println("Ошибка! Вводите только значения пунктов меню");
            readed = readChoice();
        }
        return readed;
    }

    protected static void arrToBinFile(int[] array, Scanner scannerToBinFile){ // сохранение бинарного файла
        System.out.println("Введите имя файла для сохранения");
        String input = scannerToBinFile.nextLine().trim();

        if(input.isEmpty()){
            System.out.println("Имя файла не может быть пустым! Введите имя файла\n");
            return;
        }

        String filename = input.endsWith(".bin") ? input : input + ".bin";

        File file = new File(filename);
        if (file.exists()) {
            System.out.println("Файл с именем " + filename + " уже существует!");
            System.out.println("Выберите другое имя файла\n");
            return;
        }

        try(DataOutputStream dos = new DataOutputStream(new FileOutputStream(filename))){
            dos.writeInt(array.length);
            for(int i = 0; i < array.length; i++){
                dos.writeInt(array[i]);
            }
            System.out.println("Сохранено успешно в файл " + filename);
            System.out.println("Сохранённый массив: " + Arrays.toString(array)+"\n");
        } catch (FileNotFoundException e){
            System.out.println("Плохое имя файла\n");
        } catch (IOException e){
            System.out.println("Ошибка записи\n");
        }
    }

    protected static int[] arrFromBinFile(Scanner scannerFromBinFile){ // чтение бинарного файла
        System.out.println("Введите имя файла, который нужно прочитать: ");
        String input = scannerFromBinFile.nextLine().trim();

        if(input.isEmpty()){
            System.out.println("Вы не ввели имя файла!\n");
            return null;
        }

        String filename = input.endsWith(".bin") ? input : input + ".bin";

        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("Файл с именем " + filename + " не существует!");
            System.out.println("Введите другое имя файла\n");
            return null;
        }

        int[] temparr = null;
        try(DataInputStream dis = new DataInputStream(new FileInputStream(filename))) {
            int size = dis.readInt();
            temparr = new int[size];
            for(int i = 0; i < size; i++)
            {
                temparr[i] = dis.readInt();
            }
            System.out.println("Файл успешно прочитан: " + size + " " + Arrays.toString(temparr) +"\n");
            return temparr;
        }catch (FileNotFoundException e){
            System.out.println("Файл не найден " + filename+"\n");
        } catch (IOException e){
            System.out.println("Ошибка чтения\n");
        }
        return temparr;
    }

    protected static void arrTotxtFile(int[] array, Scanner scannerToTxtFile){ // сохранение текстового файла МАССИВ
        System.out.println("Введите имя файла для сохранения");
        String input = scannerToTxtFile.nextLine().trim();

        if(input.isEmpty()){
            System.out.println("Имя файла не может быть пустым! Введите имя файла\n");
            return;
        }

        String filename = input.endsWith(".txt") ? input : input + ".txt";

        File file = new File(filename);
        if (file.exists()) {
            System.out.println("Файл с именем " + filename + " уже существует!");
            System.out.println("Выберите другое имя файла\n");
            return;
        }

        StringBuilder str = new StringBuilder("Длина массива: " + array.length + "\nМассив: ");
        try(BufferedWriter br = new BufferedWriter(new FileWriter(filename))){
            for (int i = 0; i < array.length; i++) {
                str.append(array[i] + " ");
            }
            br.write(str.toString());
            System.out.println("Сохранено успешно в файл " + filename);
            System.out.println("Сохранённый массив: " + Arrays.toString(array));
        } catch (FileNotFoundException e){
            System.out.println("Плохое имя файла");
        } catch (IOException e){
            System.out.println("Ошибка записи");
        }
    }

    protected static int[] arrFromtxtFile(Scanner scannerFromTxtFile) { // чтение текстового файла МАССИВ
        System.out.println("Введите имя файла, который нужно прочитать: ");
        String input = scannerFromTxtFile.nextLine().trim();

        if(input.isEmpty()){
            System.out.println("Вы не ввели имя файла!\n");
            return null;
        }

        String filename = input.endsWith(".txt") ? input : input + ".txt";

        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("Файл с именем " + filename + " не существует!");
            System.out.println("Введите другое имя файла\n");
            return null;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String lengthLine = br.readLine();
            if (lengthLine == null) { // читаем первую строку
                System.out.println("Файл пуст или в нём нет массива\n");
                return null;
            }

            String arrayLine = br.readLine();
            if (arrayLine == null) { // читаем вторую строку
                System.out.println("Файл пуст или в нём нет массива\n");
                return null;
            }
            String lengthStr = lengthLine.replace("Длина массива:", "").trim();
            int lengthArray = Integer.parseInt(lengthStr);

            String arrayData = arrayLine.replace("Массив:", "").trim();
            String[] array = arrayData.split(" ");

            if(array.length != lengthArray){
                System.out.println("Несоответствие данных в файле\n");
                return null;
            }

            int[] returnArray = new int[lengthArray];
            for (int i = 0; i < array.length; i++) {
                returnArray[i] = Integer.parseInt(array[i]);
            }
            System.out.println("Файл успешно прочитан: " + lengthStr + " " + Arrays.toString(returnArray)+"\n");
            return returnArray;

        }catch (FileNotFoundException e){
            System.out.println("Файл не найден " + filename+"\n");
        } catch (NumberFormatException e){
            System.out.println("Некорректные данные в файле\n");
        } catch (IOException e){
            System.out.println("Ошибка чтения\n");
        }

        return null;
    }

    protected static void lineTotxtFile(String line, Scanner scannerToTxtFile){ // сохранение текстового файла СТРОКА
        System.out.println("Введите имя файла для сохранения");
        String input = scannerToTxtFile.nextLine().trim();

        if(input.isEmpty()){
            System.out.println("Вы не ввели имя файла!\n");
            return;
        }

        String filename = input.endsWith(".txt") ? input : input + ".txt";

        File file = new File(filename);
        if (file.exists()) {
            System.out.println("Файл с именем " + filename + " уже существует!");
            System.out.println("Выберите другое имя файла\n");
            return;
        }

        StringBuilder str = new StringBuilder(line);
        try(BufferedWriter br = new BufferedWriter(new FileWriter(filename))){
            br.write(str.toString());
            System.out.println("Сохранено успешно в файл " + filename);
            System.out.println("Сохранённая строка: " + "\n" +line + "\n");
        } catch (FileNotFoundException e){
            System.out.println("Плохое имя файла");
        } catch (IOException e){
            System.out.println("Ошибка записи");
        } catch (Exception e) {
            System.out.println("Произошла ошибка. Попробуйте снова\n");
        }
    }

    protected static String lineFromtxtFile(Scanner scannerFromTxtFile) { // чтение текстового файла СТРОКА
        System.out.println("Введите имя файла, который нужно прочитать: ");
        String input = scannerFromTxtFile.nextLine().trim();

        if(input.isEmpty()){
            System.out.println("Вы не ввели имя файла!\n");
            return null;
        }

        String filename = input.endsWith(".txt") ? input : input + ".txt";

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            StringBuilder str = new StringBuilder();
            String line;
            int countStr = 0;

            System.out.println("Содержимое файла");
            while ((line = br.readLine()) != null){
                countStr++;
                System.out.println("[" + "Строка " +  countStr + "]" + ": " + line);
                if(str.length() > 0) { // StringBulder пустой = 1 строка
                    str.append("\n");
                }
                str.append(line);  // добавить строку
            }

            String result = str.toString().trim();

            if (result.isEmpty()) {
                System.out.println("Файл пуст\n");
                return null;
            }

            System.out.println("Файл успешно прочитан " + filename + "\n");
            return result;

        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден: " + filename + "\n");
        } catch (IOException e) {
            System.out.println("Ошибка чтения");
        }
        return null;
    }
}
