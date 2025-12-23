#  CSV Data Analysis
## Overview
This assignment performs data analysis on sales data provided in CSV format.
The objective is to demonstrate proficiency with Java **Streams API**, **lambda expressions**,
and **functional-style data aggregation**.

The application reads CSV data, converts it into Java objects, and executes
analytical queries such as aggregation and grouping.

---

## Approach
- CSV data is read using Java NIO APIs (`Files`, `Path`).
- Each CSV row is mapped to a domain object (`SalesRecord`).
- Java Streams and lambda expressions are used to:
    - Calculate total sales
    - Group sales by category
    - Count orders per category
- No external CSV libraries are used to keep the solution lightweight and focused
  on core Java APIs.

---

## How to Run

### Run Application
Run the `CsvAnalysisMain` class from the IDE.

### Run Unit Tests
Run the `SalesAnalyticsTest` class from the IDE.


### Sample Input
```csv
orderId,product,category,amount
1,Laptop,Electronics,75000
2,Phone,Electronics,30000
3,Shoes,Fashion,4000
4,TShirt,Fashion,1500
5,Headphones,Electronics,2000
```

### Sample Output
```
Total Sales: 112500
Sales By Category: {Electronics=107000, Fashion=5500}
Order Count By Category: {Electronics=3, Fashion=2}
```

---

## Assumptions
1. CSV file is well-formed and follows the expected schema.
2. The first row of the CSV file is treated as a header.
3. Numeric fields contain valid values.
4. The dataset is small enough to be processed in memory using Java Streams.

---
