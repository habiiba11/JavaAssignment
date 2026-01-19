package JavaAssignment;

import java.util.Scanner;

public class TernaryOperators {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter first number: ");
        int num1 = input.nextInt();

        System.out.println("Enter second number: ");
        int num2 = input.nextInt();

        String greater = (num1 <= num2) ? "Number 1 is greater" : "Number 2 is greater";
        System.out.println(greater);

        String result1 = (num1 % 2 ==0 ) ? "Even": "Odd";
        System.out.println("Number 1 is " + result1);

        String result2 = (num2 % 2 ==0 ) ? "Even": "Odd";
        System.out.println("Number 2 is " + result2);


    }
}
