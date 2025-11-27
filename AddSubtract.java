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

        System.out.println("Addition: " + sum);
        System.out.println("Subtraction: " + difference);
 
        input.close();
    }
}

git commit -m "first commit"
git branch -M main
git remote add origin https://github.com/ptlvaibhav/It035-pract.git
git push -u origin main