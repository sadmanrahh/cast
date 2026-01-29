package com.quant.cast.service;

import com.quant.cast.model.CookieLogEntry;
import com.quant.cast.util.CsvParser;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.*;

@Service
public class CookieService {

    public List<String> findMostActiveCookies(File file, LocalDate date) throws IOException {

        Map<String, Integer> frequencyMap = new HashMap<>();

        for (CookieLogEntry entry : CsvParser.parse(file)) {
            if (entry.timestamp().toLocalDate().equals(date)) {
                frequencyMap.merge(entry.cookie(), 1, Integer::sum);
            }
        }

        if (frequencyMap.isEmpty()) {
            return Collections.emptyList();
        }

        int maxCount = Collections.max(frequencyMap.values());

        return frequencyMap.entrySet()
                .stream()
                .filter(e -> e.getValue() == maxCount)
                .map(Map.Entry::getKey)
                .sorted()
                .toList();
    }
}
