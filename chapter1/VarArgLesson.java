package chapter1;

public class VarArgLesson {
    public static void main(String[] args) {
        printNumbers(10, 20);
        printNumbers(1, 2, 3, 4, 5);
        printNumbers();
    }

    public static void printNumbers(int... numbers) {
        for (int number : numbers) {
            System.out.println(number);
        }
    }
    
}
