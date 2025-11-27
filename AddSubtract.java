// Write a Java Program that takes 2 input from the user for addition and subtraction
import java.util.Scanner;

public class AddSubtract {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = input.nextInt();

        System.out.print("Enter second number: ");
        int num2 = input.nextInt();

        int sum = num1 + num2;
        int difference = num1 - num2;
        int mul = num1 * num2;

        double division;
        if (num2 != 0) {
            division = num1 / num2;
        } else {
            division = Double.NaN;   // Not a Number
        }

        System.out.println("Addition: " + sum);
        System.out.println("Subtraction: " + difference);
        System.out.println("Multiply: " + mul);
        System.out.println("Division: " + (num2 != 0 ? division : "Cannot divide by zero"));

 
        input.close();
    }
}