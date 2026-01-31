package main.java.pl.domain;

import java.util.List;

public class OrderData {
    private final String state;
    private final List<Entry> lines;

    public OrderData(String id, String state, List<Entry> lines) {
        this.state = state;
        this.lines = lines;
    }

    public String state() { return state; }
    public List<Entry> lines() { return lines; }
}
