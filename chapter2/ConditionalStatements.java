package chapter2;

import java.util.Scanner;

public class ConditionalStatements {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = s.nextInt();

        if (age >= 18) {
            System.out.println("You have Access.");
        } else {
            System.out.println("Access Denied.");
        }
    }
    
}
