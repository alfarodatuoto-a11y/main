package chapter2;

public class VarArgsLesson {
    public static void main(String[] args) {
        printNumbers(10, 20);
        printNumbers(1, 2, 3, 4, 5);
        printNumbers(); // No arguments
        
    }
     public static void printNumbers(int... numbers) {
        if (numbers.length == 0) {
            System.out.println("No numbers provided.");
        } else {
            System.out.println("Numbers:");
            for (int number : numbers) {
                System.out.println(number);
            }
        }
    }
}
