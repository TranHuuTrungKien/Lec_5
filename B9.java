package lec_5;
import java.util.Scanner;
public class B9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number;
        int sum = 0;
        int count = 0;
        System.out.println("Enter numbers to calculate the average (enter 0 to stop):");
        while (true) {
            System.out.print("Enter a number (enter 0 to stop): ");
            number = scanner.nextInt();

            if (number == 0) {
                break;
            }
            sum += number;
            count++;
        }
        if (count > 0) {
            double average = (double) sum / count;
            System.out.println("The average is: " + average);
            } else {
            System.out.println("No numbers were entered.");
        }
    }
}
