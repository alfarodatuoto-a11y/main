package chapter2;

import java.util.Scanner;

public class ArrayoutPut {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask for email
        System.out.print("Enter your Email: ");
        String email = scanner.nextLine();

        // Ask for username
        System.out.print("Enter your Username: ");
        String username = scanner.nextLine();

        // Ask for password
        System.out.print("Enter your Password: ");
        String password = scanner.nextLine();

        // Output results
        System.out.println("\n--- Registration Successful ---");
        System.out.println("Email: " + email);
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);

        scanner.close();
    }
}



        

    }
    
}
