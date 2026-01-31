package main.java.pl.core;

import main.java.pl.domain.ShopProduct;

import java.util.Comparator;
import java.util.List;

public class CatalogAnalyzer {
    public List<String> getPremiumElectronics(List<ShopProduct> data) {
        return data.stream()
                .filter(p -> p.type().equalsIgnoreCase("Elektronika"))
                .filter(p -> p.cost() > 1000)
                .sorted(Comparator.comparing(ShopProduct::cost).reversed())
                .map(ShopProduct::title)
                .toList();
    }
}
