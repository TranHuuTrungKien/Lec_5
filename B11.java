package lec_5;
import java.util.*;
public class B11{
    public static void main(String args[]) {
        Random rand = new Random();
        int rollCount = 0;
        int dice1, dice2;
        
        do {
            dice1 = rand.nextInt(6) + 1; 
            dice2 = rand.nextInt(6) + 1;
            rollCount++;
            System.out.println("Roll " + rollCount + ": " + dice1 + " and " + dice2);
        } while (dice1 != dice2);
        System.out.println("You rolled doubles after " + rollCount + " tries!");
    }
}