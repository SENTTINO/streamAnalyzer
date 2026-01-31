package main.java.pl.domain;

public class Staff {
    private final String fullName;
    private final String unit;
    private final double income;

    public Staff(String fullName, String unit, double income) {
        this.fullName = fullName;
        this.unit = unit;
        this.income = income;
    }

    public String unit() { return unit; }
    public double income() { return income; }
}
