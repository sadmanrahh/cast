package com.quant.cast.util;

import com.quant.cast.model.CookieLogEntry;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

public final class CsvParser {

    private CsvParser() {}

    public static List<CookieLogEntry> parse(File file) throws IOException {
        List<CookieLogEntry> entries = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line = reader.readLine(); // skip header

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                entries.add(new CookieLogEntry(
                        parts[0].trim(),
                        OffsetDateTime.parse(parts[1].trim())
                ));
            }
        }

        return entries;
    }
}
