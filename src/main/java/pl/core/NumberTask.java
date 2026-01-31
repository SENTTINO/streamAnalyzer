package main.java.pl.core;

import java.util.List;
import java.util.stream.Collectors;

public class NumberTask {
    public List<Integer> getEvenSorted(List<Integer> input) {
        return input.stream()
                .filter(num -> num % 2 == 0)
                .sorted()
                .collect(Collectors.toList());
    }
}
