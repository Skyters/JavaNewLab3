import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Array {
    private int[] array;
    private int lengthArray;

    public Array(int lengthArray) // Конструктор ввод значений в консоль
    {
        this.lengthArray = lengthArray;

        if (!setLengthArray(lengthArray)) {
            return;
        }

        this.array = new int[lengthArray];

        Scanner scannerValueArray = new Scanner(System.in);
        System.out.print("Введите элементы массива: " + " ");

        for (int i = 0; i < array.length; i++) { // ввод массива
            int value = scannerValueArray.nextInt();
            array[i] = value;
        }
    }

    public Array(int[] Array) { //Конструктор значения забиваешь в параметр объекта

        this.lengthArray = Array.length;

        if (!setLengthArray(lengthArray)) {
            return;
        }

        this.array = new int[lengthArray];

        for(int i = 0; i < Array.length; i++) { // ввод массива
            array[i] = Array[i];
        }
    }

    public Array(Array copyArray) {  // Конструктор копирования
        this.lengthArray = copyArray.lengthArray;

        if (!setLengthArray(lengthArray)) {
            return;
        }

//        this.array = new int[copyArray.lengthArray];

//        for(int i = 0; i < copyArray.lengthArray; i++)
//        {
//            array[i] = copyArray.array[i];
//        }

        this.array = Arrays.copyOf(copyArray.array, copyArray.lengthArray);
    }

    public Array() { // Конструктор без параметров
        this.setArray(5);
        this.setRandom();
    }

    public void setArray(int lengthArray) {
        this.lengthArray = lengthArray;
        if (!setLengthArray(lengthArray)) {
            return;
        }
        this.array = new int[lengthArray];
    }

    private boolean setLengthArray(int lengthArray) {
        if (lengthArray <= 1) {
            System.out.println("Массив слишком короткий или пустой");
            return false;
        } else {
            return true;
        }
    }

    private boolean arrayIsNull() {
        if (array == null) {
            System.out.println("Массив не инициализирован");
            return true;
        }
        return false;
    }

    private String printArray() {
        System.out.println("Длинна массива: " + lengthArray);
        System.out.print("Массив: ");
        for (int i = 0; i < array.length; i++) {
            int value = array[i];
            System.out.print(value + " ");
        }
        return "";
    }

    public String nPrintArray() {
        if (arrayIsNull()) {
            return null;
        } else {
            return printArray();
        }
    }

    private String result1() {
        int sortFlag = 0;
        boolean up = true;
        boolean down = true;
        String str = "";

        for (int i = 0; i < array.length - 1; i++) {
            if (array[i] > array[i + 1] && up) {
                up = false;
            } else if (array[i] < array[i + 1] && down) {
                down = false;
            }
        }
        if (up) {
            sortFlag = 1;
            str = "Массив упорядочен по возрастанию";
        } else if(down){
            sortFlag = -1;
            str = "Массив упорядочен по убыванию";
        }
        else{
            str = "Массив не упорядочен";
        }
        return sortFlag + " - " + str;
    }

    public String printResult1 () {
        if (arrayIsNull()) {
            return null;
        } else {
            return result1();
        }
    }

    private String result2 () {
        int pol = 0;
        int otr = 0;
        int chot = 0;
        int nochot = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] > 0) {
                pol++;
            }
            if (array[i] < 0) {
                otr++;
            }
            if (array[i] % 2 == 0) {
                chot++;
            }
            if (array[i] % 2 != 0) {
                nochot++;
            }

        }
        return ("Число положительных элементов: " + pol + "\n"
                + "Число отрицательных элементов: " + otr + "\n"
                + "Число чётных элементов: " + chot + "\n"
                + "Число нечётных элементов: " + nochot);
    }

    public String printResult2 () {
        if (arrayIsNull()) {
            return null;
        } else {
            return result2();
        }
    }

    private String result3 () {
        int maxValue = array[0];
        int minValue = array[0];

        for (int i = 0; i < array.length; i++) {// мин элемент
            if (array[i] < minValue) {
                minValue = array[i];
            }
        }

        for (int i = 0; i < array.length; i++) {// макс элемент
            if (array[i] > maxValue) {
                maxValue = array[i];
            }
        }
        int result1 = maxValue - minValue;
        return ("Минимальный элемент: " + minValue + " " + "Максимальный элемент: " + maxValue + "\n"
                + "Разность между макс. и мин. элементом: " + result1);
    }
    public String printResult3 () {
        if (arrayIsNull()) {
            return null;
        } else {
            return result3();
        }
    }

    private void setRandom () {
        Random r = new Random();
        for (int i = 0; i < this.lengthArray; i++) {
            this.array[i] = r.nextInt(11) - 5;
        }
    }


    public int[] getArray () {
        return this.array;
    }

    public int getLengthArray() {
        return this.lengthArray;
    }
}

