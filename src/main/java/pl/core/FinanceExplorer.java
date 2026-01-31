package main.java.pl.core;

import main.java.pl.domain.Staff;

import java.util.*;
import java.util.stream.Collectors;

public class FinanceExplorer {
    public Map<String, Double> calculateDeptAverages(List<Staff> staff) {
        return staff.stream()
                .collect(Collectors.groupingBy(s -> s.unit(), Collectors.averagingDouble(s -> s.income())))
                .entrySet().stream()
                .filter(entry -> entry.getValue() > 5000)
                .collect(Collectors.toMap(
                        e -> e.getKey(),
                        e -> (double) Math.round(e.getValue() * 100) / 100
                ));
    }
}
