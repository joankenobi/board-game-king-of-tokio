package king.tokio;

import java.util.ArrayList;

public class Mepple {
    // el mepple es una ficha que se mueve en un tablero y se relaciona con un
    // jugador
    // el mepple solo puede moverse y efectuar acciones de interaccion
    // el metple tiene nombre, id
    final String id; // Unique indetifier (immutable once set)
    public String name;
    public Player owner; // the player who is owns, need the Player class
    public int positionX;
    public int positionY;

    // constructor
    public Mepple(String id, String name, int startX, int startY, Player owner) {

        this.id = id;
        this.name = name;
        this.positionX = startX;
        this.positionY = startY;
        this.owner = owner;

        System.out.println("Mepple created: " + this.name + " (ID: " + this.id + ")");
    }

    // Behavior
    public void moveXY(int newX, int newY) {
        // when move
        // need validation
        if (isValidMoveXY(newX, newY)) {
            this.positionX = newX;
            this.positionY = newY;
            System.out.println(this.name + " moved to (" + newX + ", " + newY + ")");
        } else {
            System.err.println(
                    "Invalid move attempted for " + this.name + ": Cannot move to (" + newX + ", " + newY + ")");
        }
    }

    // validation
    public Boolean isValidMoveXY(int newX, int newY) {
        return newX == 0 && newY >= 0 && newY < 2; // Example 1x2 board
    }

    // Getters (controlled the acces to the mepple estate)

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPositionX() {
        return positionX;
    }

    public int getPositionY() {
        return positionY;
    }

    public int getThisPositionX() {
        return this.positionX;
    }

    public int getThisPositionY() {
        return this.positionY;
    }

    public Player getOwner() {
        return owner;
    }

    // setters (Used sparingly, only when the state needs explicit, controlled
    // changes)
    public void setOwner(Player newOwner) {
        this.owner = newOwner;
        System.out.println(this.name + " is now owned by " + newOwner.getName());
    }

    public static ArrayList<Mepple> setNewMaples() {
        var mepleList = new ArrayList<Mepple>();

        mepleList.add(
                new Mepple(
                        "1",
                        "Dinosaur", 0, 0,
                        new Player(1, "playe1")));
        mepleList.add(
                new Mepple(
                        "2",
                        "Pirata", 0, 0,
                        new Player(2, "playe2")));
        mepleList.add(
                new Mepple(
                        "3",
                        "Robot", 0, 0,
                        new Player(3, "playe3")));
        mepleList.add(
                new Mepple(
                        "4",
                        "MegaMan", 0, 0,
                        new Player(4, "playe4")));

        return mepleList;
    }

}
