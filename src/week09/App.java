public class App {

    public static int[] randomNums = new int[10];
    public static boolean isRandomCreated = false;
    public static int randomIndex = 0;

    public static void main(String[] args) {

        int x = getNextValue();
        System.out.println(x);
        int y = getNextValue();
        System.out.println(y);
    }

    public static int getNextValue() {
        // 10 different random values
        if (randomIndex > 10) {
            return -1;
        }
        if (!isRandomCreated) {
            System.out.println("Random nums are created.");
            for (int i = 0; i < 10; i++) {
                randomNums[i] = (int) (Math.random() * (100 - -100 + 1)) + -100;
                System.out.print(randomNums[i] + ", ");

            }

            isRandomCreated = true;
        }

        int n = randomNums[randomIndex];
        randomIndex++;

        return n;

    }
}
