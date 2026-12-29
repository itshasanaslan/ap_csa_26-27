package week10;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        // primitive values are PAASSED BY VALUE IN METHODS
        // create an array of int with the size of 20.
        // for each number, just assign a random number on it and print it.
        // an ARRAY
        /// int[] numbers = new int[4]; just creates and waits to be changed later.
        // or just give the values. This process below is called: INITALIZATING array
        // with values
        int[] scores = { 10, 20, 30, 40 };
        // String.length() but array.length for arrays.
        for (int i = 0; i < scores.length; i++) {
            System.out.println("The number on row " + i + ": " + scores[i]);
        }

        int[] randomNums = new int[5];
        randomizeArray(randomNums);

        System.out.println(randomNums[0]);



         boolean[] values = new boolean[4];
         double[] averages = new double[10]; // = {10.23, 20,3};
         String[] names = new String[10]; // String[] names = {"bilge", "emir", "inci", "mr aslan"};
    }

    public static void randomizeArray(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int randomNumber = (int) (Math.random() * 100) + 1;
            nums[i] = randomNumber;
            System.out.print(nums[i] + ", ");
        }

    }

}
