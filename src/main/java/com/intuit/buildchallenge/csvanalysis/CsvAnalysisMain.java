package com.intuit.buildchallenge.csvanalysis;

import java.nio.file.Path;
import java.util.List;

public class CsvAnalysisMain {

    public static void main(String[] args) throws Exception {
        Path path = Path.of("src/main/resources/sales.csv");

        List<SalesRecord> records = CsvReader.readSales(path);

        System.out.println("Total Sales: " +
                SalesAnalytics.getTotalSales(records));

        System.out.println("Sales By Category: " +
                SalesAnalytics.salesByCategory(records));

        System.out.println("Order Count By Category: " +
                SalesAnalytics.orderCountByCategory(records));
    }
}
