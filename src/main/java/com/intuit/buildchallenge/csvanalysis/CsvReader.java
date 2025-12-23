package com.intuit.buildchallenge.csvanalysis;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

public class CsvReader {

    public static List<SalesRecord> readSales(Path path) throws IOException {
        return Files.lines(path)
                .skip(1)
                .map(line -> line.split(","))
                .map(data -> new SalesRecord(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        Double.parseDouble(data[3])
                ))
                .collect(Collectors.toList());
    }
}
