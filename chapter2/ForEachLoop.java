package chapter2;
import java.util.Scanner;
public class ForEachLoop {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        String[] Name = {"David","Alice","Bob","Charlie","Eve"};
        System.out.print("Enter a name to search: ");
        String search = s.nextLine();

        for(String name : Name) {

            if(name.equalsIgnoreCase(search)) {
                System.out.println("we found " + name);
                break;

            }else {
                System.out.println(name);
            }

        }
    }
}
