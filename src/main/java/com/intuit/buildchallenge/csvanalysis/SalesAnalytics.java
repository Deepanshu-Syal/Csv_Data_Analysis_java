package com.intuit.buildchallenge.csvanalysis;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SalesAnalytics {
    public static double getTotalSales(List<SalesRecord> records) {
        return records.stream()
                .mapToDouble(SalesRecord::getAmount)
                .sum();
    }

    public static Map<String, Double> salesByCategory(List<SalesRecord> records) {
        return records.stream()
                .collect(Collectors.groupingBy(
                        SalesRecord::getCategory,
                        Collectors.summingDouble(SalesRecord::getAmount)
                ));
    }

    public static Map<String, Long> orderCountByCategory(List<SalesRecord> records) {
        return records.stream()
                .collect(Collectors.groupingBy(
                        SalesRecord::getCategory,
                        Collectors.counting()
                ));
    }
}
