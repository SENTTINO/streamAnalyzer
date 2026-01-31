package main.java.pl.core;

import main.java.pl.domain.OrderData;
import main.java.pl.domain.Stats;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SalesReporter {
    public Map<String, List<Stats>> getCategoryTopThree(List<OrderData> history) {
        return history.stream()
                .filter(o -> o.state().equals("ZREALIZOWANE"))
                .flatMap(o -> o.lines().stream())
                .collect(Collectors.groupingBy(item -> item.cat(),
                        Collectors.collectingAndThen(
                                Collectors.groupingBy(item -> item.name(), Collectors.counting()),
                                map -> map.entrySet().stream()
                                        .map(e -> new Stats(e.getKey(), e.getValue()))
                                        .sorted((a, b) -> Long.compare(b.count(), a.count()))
                                        .limit(3)
                                        .collect(Collectors.toList())
                        )
                ));
    }
}