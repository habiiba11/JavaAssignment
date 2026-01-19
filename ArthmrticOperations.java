package JavaAssignment;

import java.util.Scanner;

public class ArthmrticOperations {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter first number: ");
        int num1 = input.nextInt();

        System.out.println("Enter second number: ");
        int num2 = input.nextInt();

        System.out.println(" Sum = " + (num1 + num2));
        System.out.println(" Difference = " + (num1 - num2));
        System.out.println(" Product = " + (num1 * num2));
        System.out.println(" Reminder = " + (num1 % num2));

    }
}
