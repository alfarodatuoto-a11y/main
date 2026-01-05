package chapter2;

public class ArrayLesson {
    public static void main(String[] args) {
        String names[] = {"Alice", "Bob", "Charlie", "Diana"};

        names[0]="alfaro";

        System.out.println(names[0]);
        System.out.println(names[2]);
        

        int numbers[] = {10, 20, 30, 40, 50};
        System.out.println("numbers[4]: " + numbers[4]);

        float gpas[] = {3.5f, 3.7f, 3.9f, 4.0f};
        System.out.println("gpas[1]: " + gpas[1]);

        char grades[] = {'A', 'B', 'C', 'D', 'F'};
        System.out.println("grades[0]: " + grades[0]);

        boolean answers[] = {true, false, true, true};
        System.out.println("answers[3]: " + answers[3]);


        
    }
    
}
