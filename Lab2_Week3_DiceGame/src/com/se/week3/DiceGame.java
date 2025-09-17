package com.se.week3;

import java.security.SecureRandom;
import java.util.Scanner;

public class DiceGame {
	
	static int roll() {
        SecureRandom random = new SecureRandom();
        int sum = 0;
        for (int i = 0; i < 4; i++) {
            sum += random.nextInt(6) + 1;  
        }
        return sum;
    }

    static boolean playerWins(int dieSum) {
        
        return dieSum == 7 || dieSum == 11 || dieSum == 15 || dieSum == 21;
    }

    static boolean playerLoses(int dieSum) {
        
        return dieSum == 10 || dieSum == 12 || dieSum == 19 ||
               dieSum == 20 || dieSum == 22 || dieSum == 23 ||
               dieSum == 24 || dieSum == 13;
    }

    static boolean playerSets(int dieSum) {
        
        return !playerWins(dieSum) && !playerLoses(dieSum);
    }

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);

        int sum = roll();
        System.out.println("You rolled: " + sum);

        if (playerWins(sum)) {
            System.out.println("You WIN!");
            return;
        }

        if (playerLoses(sum)) {
            System.out.println("You LOSE!");
            return;
        }

        
        int goal = sum;
        System.out.println("Your goal number is: " + goal);

        while (true) {
            System.out.print("Press Enter to roll again...");
            input.nextLine();

            int newSum = roll();
            System.out.println("You rolled: " + newSum);

            if (newSum == goal) {
                System.out.println("You rolled your goal number. You WIN!");
                break;
            }

            if (newSum == 13) {
                System.out.println("You rolled 13. You LOSE!");
                break;
            }
        }
		
		
		

	}

}
