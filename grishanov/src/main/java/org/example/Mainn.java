public class Mainn {

    public static void main(String[] args) {
        printThreeWords();
        checkSumSign();
        printColor();
        compareNumbers();
    }

    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }

    public static void checkSumSign() {
        int a = 26; // любое число
        int b = 44; // любое число
        int sum = a + b;

        if (sum >= 0) {
            System.out.println("Сумма положительная"); // условие, что выводить
        } else {
            System.out.println("Сумма отрицательная"); // условие, что выводить
        }
    }

    public static void printColor() {
        int value = 3; // любое число

        if (value <= 0) {
            System.out.println("Красный"); // условие, что выводить
        } else if (value > 0 && value <= 100) {
            System.out.println("Желтый"); // условие, что выводить
        } else {
            System.out.println("Зеленый"); // условие, что выводить
        }
    }

    public static void compareNumbers() {
        int a = 5;
        int b = 10;

        if (a >= b) {
            System.out.println("a >= b"); // условие, что выводить
        } else {
            System.out.println("a < b"); // условие, что выводить
        }
    }
}