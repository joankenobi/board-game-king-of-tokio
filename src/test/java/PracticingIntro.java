import java.lang.reflect.Type;

import java.util.Arrays;
import java.util.Iterator;

public class PracticingIntro {
    public static void main(String[] args) {
        String name = "John";
        char letter = name.charAt(0);
        float theNumber = -3.14F;
        byte theByte = -3;
        var myBool = true;
        System.out.println("hello " + "Java");
        System.out.println(letter + theByte);
        int something = letter + theByte;
        // System.out.println(myBool + letter);
        System.out.println(myBool);

        String txt = name + String.valueOf(letter);
        System.out.println(txt);

        /*
         * hola
         * this is a multi-line comment
         */
        area(-12, 3);
        exercise1();
        percentage(
                something,
                theByte);
        forEach();
        whoIschSittingThere();
        roll();
    }

    public static void area(int legth, int width) {
        int area;
        area = legth * width;
        System.out.println("the area of " + legth + " and " + width + " is " + area);
    }

    public static void exercise1() {
        String name = "joan";
        int age = 66;

        System.out.println("my name is " + name + " and i am " + age + " yaer old");
    }

    public static void percentage(int maxScore,
            int userScore) {
        double percentage = (double) userScore / maxScore * 100.0d;
        System.out.println("User's percentage is " + percentage);
        int time = 17;
        String message = (time < 12) ? "Good morning."
                : (time < 18) ? "Good afternoon."
                        : "Good evening.";
        System.out.println(message);
    }

    public static void forloop() {
        for (int i = 0; i < 5; i++) {
            System.out.println(i);
            /*
             * Statement 1 is executed (one time) before the execution of the code block.
             * 
             * Statement 2 defines the condition for executing the code block.
             * 
             * Statement 3 is executed (every time) after the code block has been executed.
             */
        }
    }

    public static void forEach() {
        String[] cars = { "Volvo", "Ford", "anotherCar", "Carrito" };

        for (String car : cars) {
            System.out.println(car);
        }
    }

    // public static void whichEach() {
    // String[] cars = { "Volvo", "Ford", "anotherCar", "Carrito" };
    // for (String car : cars) {
    // switch (car.length()) {
    // case 4:

    // break;

    // default:
    // break;
    // }
    // }
    // }

    public static void whoIschSittingThere() {

        // Create a program that prints the seat numbers in a theater row, showing both
        // the seat number (the index) and who is sitting there (the value):

        String[] theaterRow = { "1maria", "2Juean", "3pedro", "4carlos", "5ernesto", "6fabian", "7marta" };

        for (int seat = 0; seat < theaterRow.length; ++seat) {
            System.out.println(theaterRow[seat] + " is sitting in " + (seat + 1) + " seat number");
        }
    }

    public static String roll() {
        String[] faces;
        faces = new String[6];
        var l = Arrays.asList(faces);
        int n = (int) (Math.random() * (faces.length + 1));
        System.out.println(l);
        return "";
    }

}
