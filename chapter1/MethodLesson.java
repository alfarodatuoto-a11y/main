package chapter1;

public class MethodLesson {
    public static void main(String[] args) {
        greetUser("Alice");
        greetUser("Bob");
    }

    public static void greetUser(String name) {
        System.out.println("Hello, " + name + "!");
    }
}
