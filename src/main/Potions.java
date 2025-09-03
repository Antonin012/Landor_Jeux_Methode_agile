package main;

public class Potions implements Items {
    public String name;
    public int value;
    public int tourRestant;

    public Potions(String name, int value, int tourRestant) {
        this.name = name;
        this.value = value;
        this.tourRestant = tourRestant;
    }

    public int getValue(){
        return this.value;
    }
}
