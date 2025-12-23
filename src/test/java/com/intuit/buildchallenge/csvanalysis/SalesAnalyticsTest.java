package com.intuit.buildchallenge.csvanalysis;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class SalesAnalyticsTest {

    @Test
    void testTotalSales() {
        List<SalesRecord> records = List.of(
                new SalesRecord(1, "Laptop", "Electronics", 75000),
                new SalesRecord(2, "Shoes", "Fashion", 4000)
        );

        assertEquals(79000,
                SalesAnalytics.getTotalSales(records));
    }

    @Test
    void testSalesByCategory() {
        List<SalesRecord> records = List.of(
                new SalesRecord(1, "Laptop", "Electronics", 75000),
                new SalesRecord(2, "Phone", "Electronics", 30000)
        );

        assertEquals(105000,
                SalesAnalytics.salesByCategory(records)
                        .get("Electronics"));
    }
}
