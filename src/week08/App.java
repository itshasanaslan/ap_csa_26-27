package week08;

public class App {
    public static void main(String[] args) {
        // for (initialization; condition; incrementation )

        // 0 to 20
        // %

        for (int i = 0; i < 10; i++) {
            System.out.println(i);
            int number = 3;
        }

        

   

        for (int c = 0; c <= 20; c++) {
            if (c % 3 == 0 && c != 0) {
                System.out.print("Triplet!, ");
                continue;
            }

            if (c % 2 == 0) {
                System.out.print(c + ",");
            }

        }

    }
}
