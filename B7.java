package lec_5;
import java.util.Scanner;
import java.util.Random;
public class B7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int secretNumber = random.nextInt(100) + 1;
        int guess;
        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("Try to guess the number I'm thinking of (between 1 and 100).");
        while (true) {
            System.out.print("Your guess: ");
            guess = scanner.nextInt();

            if (guess < 1 || guess > 100) {
                System.out.println("Please enter a number between 1 and 100.");
            } else if (guess > secretNumber) {
                System.out.println("Your number is higher than the secret number.");
            } else if (guess < secretNumber) {
                System.out.println("Your number is lower than the secret number.");
            } else {
                System.out.println("Congratulations! You guessed correctly!");
                break;
            }
        }
    }
}
