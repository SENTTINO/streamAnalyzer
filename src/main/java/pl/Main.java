package main.java.pl;

import main.java.pl.core.*;
import main.java.pl.domain.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== ANALIZA DANYCH - RAPORTY ===");

        // Zadanie 1
        List<Integer> rawData = Arrays.asList(15, 8, 23, 4, 42, 16, 11, 30, 7, 19, 2, 35, 28, 13, 6);
        System.out.println("Zadanie 1 (Liczby): " + new NumberTask().getEvenSorted(rawData));

        // Zadanie 2
        List<ShopProduct> products = Arrays.asList(
                new ShopProduct("Laptop Dell", "Elektronika", 3500.00),
                new ShopProduct("Mysz Logitech", "Elektronika", 150.00),
                new ShopProduct("Monitor Samsung", "Elektronika", 1200.00),
                new ShopProduct("Klawiatura Razer", "Elektronika", 450.00),
                new ShopProduct("Smartfon iPhone", "Elektronika", 4500.00),
                new ShopProduct("Krzesło biurowe", "Meble", 800.00),
                new ShopProduct("Słuchawki Sony", "Elektronika", 350.00),
                new ShopProduct("Tablet Samsung", "Elektronika", 2200.00),
                new ShopProduct("Biurko", "Meble", 1500.00),
                new ShopProduct("Drukarka HP", "Elektronika", 900.00)
        );
        System.out.println("Zadanie 2 (Premium): " + new CatalogAnalyzer().getPremiumElectronics(products));

        // Zadanie 3
        List<Staff> staffMembers = Arrays.asList(
                new Staff("Anna Kowalska", "IT", 8000.00),
                new Staff("Jan Nowak", "IT", 7500.00),
                new Staff("Maria Wiśniewska", "HR", 4500.00),
                new Staff("Piotr Zieliński", "IT", 9000.00),
                new Staff("Katarzyna Lewandowska", "HR", 4800.00),
                new Staff("Tomasz Kamiński", "Sprzedaż", 5500.00),
                new Staff("Agnieszka Wójcik", "Sprzedaż", 6000.00),
                new Staff("Michał Kowalczyk", "IT", 8500.00),
                new Staff("Ewa Szymańska", "HR", 5000.00),
                new Staff("Paweł Dąbrowski", "Sprzedaż", 5800.00),
                new Staff("Magdalena Król", "Marketing", 6500.00),
                new Staff("Krzysztof Piotrowski", "Marketing", 7000.00),
                new Staff("Joanna Grabowska", "HR", 4200.00),
                new Staff("Adam Pawlak", "Sprzedaż", 6200.00)
        );
        System.out.println("Zadanie 3 (Działy): " + new FinanceExplorer().calculateDeptAverages(staffMembers));

        // Zadanie 4
        List<OrderData> orders = Arrays.asList(
                new OrderData("ORD001", "ZREALIZOWANE", Arrays.asList(
                        new Entry("Laptop Dell", "Elektronika", 1, 3500),
                        new Entry("Mysz Logitech", "Elektronika", 2, 150),
                        new Entry("Biurko Ikea", "Meble", 1, 800)
                )),
                new OrderData("ORD002", "ZREALIZOWANE", Arrays.asList(
                        new Entry("Laptop Dell", "Elektronika", 1, 3500),
                        new Entry("Monitor Samsung", "Elektronika", 1, 1200),
                        new Entry("Krzesło Herman Miller", "Meble", 1, 2500)
                )),
                new OrderData("ORD004", "ZREALIZOWANE", Arrays.asList(
                        new Entry("Monitor Samsung", "Elektronika", 2, 1200),
                        new Entry("Klawiatura Razer", "Elektronika", 1, 450),
                        new Entry("Lampa LED", "Oświetlenie", 3, 120)
                )),
                new OrderData("ORD005", "ZREALIZOWANE", Arrays.asList(
                        new Entry("Laptop Dell", "Elektronika", 1, 3500),
                        new Entry("Biurko Ikea", "Meble", 1, 800),
                        new Entry("Lampa LED", "Oświetlenie", 2, 120)
                )),
                new OrderData("ORD006", "ZREALIZOWANE", Arrays.asList(
                        new Entry("Mysz Logitech", "Elektronika", 1, 150),
                        new Entry("Klawiatura Razer", "Elektronika", 1, 450),
                        new Entry("Krzesło Herman Miller", "Meble", 1, 2500)
                )),
                new OrderData("ORD008", "ZREALIZOWANE", Arrays.asList(
                        new Entry("Monitor Samsung", "Elektronika", 1, 1200),
                        new Entry("Lampa LED", "Oświetlenie", 1, 120),
                        new Entry("Dywan", "Dekoracje", 1, 350)
                )),
                new OrderData("ORD009", "ZREALIZOWANE", Arrays.asList(
                        new Entry("Mysz Logitech", "Elektronika", 3, 150),
                        new Entry("Biurko Ikea", "Meble", 1, 800)
                )),
                new OrderData("ORD010", "ZREALIZOWANE", Arrays.asList(
                        new Entry("Klawiatura Razer", "Elektronika", 1, 450),
                        new Entry("Krzesło Herman Miller", "Meble", 1, 2500),
                        new Entry("Dywan", "Dekoracje", 1, 350)
                ))
        );

        System.out.println("Zadanie 4 (Top 3 w kategoriach):");
        new SalesReporter().getCategoryTopThree(orders).forEach((cat, list) -> {
            System.out.println(" -> " + cat + ": " + list);
        });
    }
}