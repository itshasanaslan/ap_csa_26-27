package revision;

import java.util.Scanner;

public class Revise {
    public static void main(String[] args) {

        // local variable

        String s = stripAndReverse("hello", "z");
        System.out.println(s);
        
    }

    public static int totalBonusPoints(int days, int baseTarget) {
        // Write your solution here
        if (days <= 0) {
            return 0;
        }

        int total = 0;

        for (int d = 1; d <= days; d++) {
            // for each day
            int goal = 0;//getDailyGoal(d);

            if (goal >= baseTarget * 2) {
                total += 10;
            }

            else if (goal >= baseTarget) {
                total += 5;
            }
        }
        return total;

    }

    public static String stripAndReverse(String text, String target) {
        /**
         * distract the target from text and reverses
         * returns stripAndReverse
         */
        if (!(text != null && target != null && target.length() > 0)) // check for existence
            return null;

        String text_str = text;
        String stripAndReverse = "";
        String cripped_str = "";
        int len_target = target.length();

        int ind_target = text_str.indexOf(target);

        while (ind_target > 0) {
            cripped_str += text_str.substring(0, ind_target); // building cripped text
            text_str = text_str.substring(ind_target + len_target); // holds remainning part
            ind_target = text_str.indexOf(target);
        } // while (ind_target>0)

        cripped_str += text_str;
        // reverses the cripped text
        for (int i = cripped_str.length() - 1; i >= 0; i--)
            stripAndReverse += cripped_str.substring(i, i + 1);

        return stripAndReverse;
    } // str

}
