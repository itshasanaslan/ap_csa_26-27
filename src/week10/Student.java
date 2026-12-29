package week10;

public class Student {
    // attributes grades, canPassTheClass, name
    // study, socialize
    // instance variables
    int[] grades;
    String name;

    // constructor
    public Student(String name, int[] grades) {
       this.name = name;
        this.grades = grades;
    }

    public void study() {
        System.out.println(name + " is studying now.");
    }

    public void socialize() {
        System.out.println(name + " is socializing now. There are friends!");
    }

    public boolean canPass() {
        int sum = 0;
        int howMany = 0;
        for (int i = 0; i < this.grades.length; i++) {
            sum += this.grades[i];
            howMany++;
        }

        int average = sum / howMany;

        if (average > 59) {
            return  true;
        }

        else {
            return false;
        }
    }

}