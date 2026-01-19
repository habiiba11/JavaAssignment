package JavaAssignment;

import java.util.Scanner;

public class LogicalOperators {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter first number: ");
        int num1 = input.nextInt();

        System.out.println("Enter second number: ");
        int num2 = input.nextInt();

        if (num1 > 0 && num2 >0 ){
            System.out.println("Both are positive");
        } else if (num1 > 0 || num2 > 0 ) {
            System.out.println("One is positive");
        } else {
            System.out.println("No positives");
        }


    }
}
