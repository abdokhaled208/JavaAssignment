
package JavaAssignment;

import java.util.Scanner;

public class NumberAnalyzer {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=");
            System.out.println("Number Analyzer Menu");
            System.out.println("=========================");
            System.out.println("1 - Numbers 10 to 1");
            System.out.println("2 - Even/Odd Report");
            System.out.println("3 - Number Type");
            System.out.println("4 - Sum Between Two Numbers");
            System.out.println("5 - Exit");
            System.out.println("=========================");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    printNumbersDescending();
                    break;

                case 2:
                    printEvenOrOdd();
                    break;

                case 3:
                    System.out.print("Enter a number: ");
                    int number = scanner.nextInt();

                    System.out.println("Result: " + checkNumberType(number));
                    break;

                case 4:
                    System.out.print("Enter first number: ");
                    int number1 = scanner.nextInt();

                    System.out.print("Enter second number: ");
                    int number2 = scanner.nextInt();

                    int sum = calculateSum(number1, number2);

                    System.out.println("Sum = " + sum);
                    break;

                case 5:
                    System.out.println("Thank you for using Number Analyzer.");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

            System.out.println();

        } while (choice != 5);

        scanner.close();
    }


    public static void printNumbersDescending() {

        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }
    }


    public static void printEvenOrOdd() {

        for (int i = 1; i <= 10; i++) {

            if (i % 2 == 0) {
                System.out.println(i + " -> Even");
            } else {
                System.out.println(i + " -> Odd");
            }
        }
    }

    public static String checkNumberType(int number) {

        if (number > 0) {
            return "Positive";
        } else if (number < 0) {
            return "Negative";
        } else {
            return "Zero";
        }
    }

    public static int calculateSum(int number1, int number2) {

        return number1 + number2;
    }
}