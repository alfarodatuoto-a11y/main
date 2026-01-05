package chapter1;
import java.util.Scanner;

public class output {
    public static void main(String[] args) {
        float numOne;
        float numTwo;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        numOne = scanner.nextFloat();

        System.out.print("Enter second number: ");
        numTwo = scanner.nextFloat();

        float sum = numOne + numTwo;
        System.out.println("The sum of " + numOne + " and " + numTwo + " is " + sum);
    }
}
