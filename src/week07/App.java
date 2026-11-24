package week07;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        // loop
        // run a block of code more than once
        int fingers = 1;

        while (fingers < 11) {
            System.out.println("Helloo " + fingers);
            fingers++;
            int x = 3; // local variable. It will stay here and no one can see it. Not accesible from
                       // anywhere.
            // an infinite loop will happen if there are no valid update statement for the
            // boolean
        }

        // 1 to 10
        // even numbers

        guessTheNumberGame();

    }

    public static void guessTheNumberGame() {
        // that reads min max values from the user
        // generates a number in between (inclusive)
        // then asks user to guess it.

        // we will keep track of it

        Scanner reader = new Scanner(System.in);

        System.out.print("Enter the min value: ");
        int min = reader.nextInt();

        System.out.print("Enter the max value: ");
        int max = reader.nextInt();

        System.out.println("Generating a random value between " + min + "-" + max + " inclusively.");
        int randomValue = (int) (Math.random() * (max - min + 1)) + min;

        /*
         * VERSION 1 IS BELOW:
         * while (true) {
         * 
         * // ask user to guess
         * System.out.print("Can you guess: ");
         * int guess = reader.nextInt();
         * 
         * if (guess == randomValue) {
         * System.out.print("Congrats!!!! You won!");
         * break;
         * 
         * } else {
         * System.out.print("Boooooo! You lost!");
         * System.out.println("(testing: random value is: " + randomValue + ")");
         * }
         * 
         * }
         */

        //

        // VERSION 2
        boolean isGameOver = false;
        int attempt = 1;
        while (!isGameOver) {
            // ask user to guess
            System.out.print("Attempt " + attempt + ": " + "Can you guess: ");

            int guess = reader.nextInt();

            if (guess == randomValue) {
                System.out.println("Congrats!!!! You won! you guessed it in " + attempt + " attempts!");

            } else {
                System.out.println("Boooooo! That's wrong!");

            }

            attempt++; // increment by one attempt = attempt + 1; or attempt += 1;
            isGameOver = !(randomValue != guess);
        }

    }
}
