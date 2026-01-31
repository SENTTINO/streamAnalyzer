package main.java.pl.domain;

public class Entry {
    private final String name;
    private final String cat;
    private final double price;

    public Entry(String name, String cat, int qty, double price) {
        this.name = name;
        this.cat = cat;
        this.price = price;
    }

    public String name() { return name; }
    public String cat() { return cat; }
}