package main.java.pl.domain;

public class Stats {
    private final String productName;
    private final long count;

    public Stats(String productName, long count) {
        this.productName = productName;
        this.count = count;
    }

    public String productName() { return productName; }
    public long count() { return count; }

    @Override
    public String toString() {
        return productName + " [ilość: " + count + "]";
    }
}