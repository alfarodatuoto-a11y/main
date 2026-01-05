package chapter2;
import java.util.Scanner;
public class ForLoop {
    public static void main(String[] args) {

        String[] username = {"alfaro"};
        String[] password = {"alfarodatu"};

        Scanner s = new Scanner(System.in);

        System.out.print("Enter username: ");
        String inputUsernames = s.nextLine();

        System.out.print("Enter password: ");
        String inputPasswords = s.nextLine();

        for(int i = 0; i < username.length; i++) {
            if(inputUsernames.equals(username[i]) && inputPasswords.equals(password[i])) {
                System.out.println("Login successful!");
            } else {
                System.out.println("Login failed!");
            }
        }

    }
}
