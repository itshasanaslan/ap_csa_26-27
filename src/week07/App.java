package week07;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

    
        // # * # * # * # *           
        // # hashtag * asterisk
        // # * 
        int timesPrinted = 0;

            while (timesPrinted < 8) {
            
                if (timesPrinted % 2 == 0) {
                    System.out.print("# ");
                }
                else {
                    System.out.print("* ");
                }
            
                timesPrinted++;
        }


            System.out.println("AFter first while.");
        // print asterisk 10 times.
        timesPrinted = 0;
        while (timesPrinted < 10) {
            System.out.print("* ");
            timesPrinted++;
      
        }


            // print all the numbers from 10 to 0 INCLUSIVELY.
            //10 9 8 7 6 5 4 3 2 1 0


        // prrint from x to y.
        // do x times

        // 0 10



// leetcode
    
    }

    public static void reminder() {
        int count = 0;
        int k = 1;
        while (k < 100) {
            if (k % 3 == 0 && k % 5 == 0) {
                count++;
                System.out.println(k);
            }
            k++;
        }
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
