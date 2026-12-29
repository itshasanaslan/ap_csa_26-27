package week10;

public class Telescope {
    String owner;

    // constructor method
    public Telescope(String name) {
        owner = name;
        System.out.println("A telescope is created. This is " + name + "'s telescope");
    }

    public void lookAtTheSky() {
        System.out.println(owner + "'s telescope is looking at the sky");
    }

    public void zoom(int times) {
        System.out.println(owner + "'s telescope is zooming " + times + " times.");
    }
}