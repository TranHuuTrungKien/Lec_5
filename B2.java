package lec_5;
import java.util.Scanner;
public class B2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer from 2 to 9: ");
        int number = scanner.nextInt();
        if (number < 2 || number > 9) {
            System.out.println("Invalid input. Please enter a number between 2 and 9.");
        } else {
            System.out.println("Multiplication table for " + number + ":");
            for (int i = 1; i <= 10; i++) {
                System.out.println(number + " x " + i + " = " + (number * i));
            }
        }
    }
}
