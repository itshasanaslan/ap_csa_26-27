package week10;

import java.util.Scanner;

public class NewYear {
    public static void main(String[] args) {
        // has a name - telescope
        // has attributes like color, shape, owner
        // has a function

        Telescope myTelescope = new Telescope("bilge");
         Telescope emirsTelescope = new Telescope("emir");
        myTelescope.lookAtTheSky();
        emirsTelescope.zoom(5);

        // attributes grades, canPassTheClass, name
        // study, socialize
        int[] scores = new int[5];
        App.randomizeArray(scores);
        Student student1 = new Student("bilge", scores );

        System.out.println(student1.name);
       
        System.out.println("Can student pass: " + student1.canPass());


    }
}
