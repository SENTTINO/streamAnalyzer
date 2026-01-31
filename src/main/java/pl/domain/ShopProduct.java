package main.java.pl.domain;

public class ShopProduct {
    private final String title;
    private final String type;
    private final double cost;

    public ShopProduct(String title, String type, double cost) {
        this.title = title;
        this.type = type;
        this.cost = cost;
    }

    public String title() { return title; }
    public String type() { return type; }
    public double cost() { return cost; }
}