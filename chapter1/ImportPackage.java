package chapter1;

import java.util.*;

public class ImportPackage {
    public static void main(String[] args) {
        String x;
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your NAme: ");
        x= s.nextLine();
        System.out.println("Subrang Pogi mo Idol" + x);

    }
    class integer{
        int x;
        Scanner s =new Scanner(System.in);
        System.out.println("Enter your Number: ");
        x= s.nextInt();
        System.out.println("Your number is 100% " + x);

    }
    class floats{
        float y;
        Scanner s =new Scanner(System.in);
        System.out.println("Enter your Gpa: ");
        y= s.nextFloat();
        System.out.println("Your Gpa is 100% " + y);

    }
    class Doubles{
        double z;
        Scanner s =new Scanner(System.in);
        System.out.println("Enter your Height: ");
        z= s.nextDouble();
        System.out.println("Your Height is 100% " + z);

    }
    class Longs{
        long a;
        Scanner s =new Scanner(System.in);
        System.out.println("Enter your Distance: ");
        a= s.nextLong();
        System.out.println("Your Distance is 100% " + a);

    }
    class bytes{
        byte b;
        Scanner s =new Scanner(System.in);
        System.out.println("Enter your Age: ");
        b= s.nextByte();
        System.out.println("Your Age is 100% " + b);
    }
    

}
