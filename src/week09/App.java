package week09;

public class App {

    public static int[] randomNums = new int[10];
    public static boolean isRandomCreated = false;
    public static int randomIndex = 0;

    public static void main(String[] args) {

        // System.out.println("The max value is " + findMax() );
        // MCQ 45
        // FRQ 4 6-7
        // the first 2 frq questions are about loops and Strings

        // String name = "emir"; //String literal

        // how many letter 'c' are there in this string

        String text1 = "hello, welcome to my course. I like computers!";
        String letter = "c";
        int howManyTimes = findOccurrencesOfALetter(text1, letter);
        System.out.println("The text is: " + text1);
        System.out.println("And the letter " + letter + " repeated " + howManyTimes + " times.");
        // apples and bananas and bananas are delicious nanas! // na


         String text2 = "apples and bananas and bananas are delicious nanas!";
        String letter2 = "na";
        int howManyTimes2 = findOccurrencesOfAPhrase(text2, letter2);
        System.out.println("The text is: " + text2);
        System.out.println("And the phrase " + letter2 + " repeated " + howManyTimes2 + " times.");
    }

    // case-sensitive = İt must exactly be the same letter if capital, capital. if
    // Lower, lower.
    // if task says case-insensitive, just accept both of them.
    // a method that will receive a String from parameter and counts letter
    // occurrence.
    public static int findOccurrencesOfALetter(String text, String repeatingLetter) {
        int count = 0;
        int textLength = text.length();
        text = text.toLowerCase();
        repeatingLetter = repeatingLetter.toLowerCase();

        for (int i = 0; i < textLength; i++) {
            String letterAtThisPosition = text.substring(i, i + 1);
            // System.out.println(letterAtThisPosition);
            if (repeatingLetter.equals(letterAtThisPosition)) {
                // found an occurrence
                count++;
            }

        }

        return count;
    }




      public static int findOccurrencesOfAPhrase(String text, String repatingPhrase) {
        int count = 0;
        int lengthOfPhrase = repatingPhrase.length();
      
        text = text.toLowerCase();
        repatingPhrase = repatingPhrase.toLowerCase();

        for (int i = 0; i < text.length() - lengthOfPhrase; i++) {
            String phraseAtThisPosition = text.substring(i, i + lengthOfPhrase);
            // System.out.println(letterAtThisPosition);
            if (repatingPhrase.equals(phraseAtThisPosition)) {
                // found an occurrence
                count++;
            }

        }

        return count;
    }


    public static int getNextValue() {
        // 10 different random values
        if (randomIndex > 9) {
            return -1;
        }
        if (!isRandomCreated) {
            System.out.println("Random nums are created.");
            for (int i = 0; i < 10; i++) {
                randomNums[i] = (int) (Math.random() * (100 - -100 + 1)) + -100;
                System.out.print(randomNums[i] + ", ");

            }
            System.out.println();
            isRandomCreated = true;
        }

        int n = randomNums[randomIndex];
        randomIndex++;

        return n;

    }

    public static int findMax() {
        int current = getNextValue();
        int max = Integer.MIN_VALUE;
        while (current != -1) {
            if (current > max) {
                max = current;
            }

            current = getNextValue();
        }
        return max;
    }
}
