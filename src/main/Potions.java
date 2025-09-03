package main;

public class Potions implements Items {
    public String name;
    public String value;
    public int tourRestant;

    public Potions(String name, String value, int tourRestant) {
        this.name = name;
        this.value = value;
        this.tourRestant = tourRestant;
    }

    public int getValue() {
        return 1;
    }
}
