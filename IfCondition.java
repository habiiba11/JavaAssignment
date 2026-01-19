package JavaAssignment;

import java.util.Scanner;

public class IfCondition {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter first number: ");
        int num1 = input.nextInt();

        System.out.println("Enter second number: ");
        int num2 = input.nextInt();

        if (num1 > num2) {
            System.out.println("Number 1 is greater.");
        }
        else if (num2 > num1) {
            System.out.println("Number 2 is greater.");
        }
        else{
            System.out.println("Both number are equal");
        }


        if (num1 == num2){
            System.out.println("The two number are equal.");
        } else {
            System.out.println("The two number are not equal.");
        }
    }
}

