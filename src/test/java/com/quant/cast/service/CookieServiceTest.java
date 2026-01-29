package com.quant.cast.service;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.nio.file.Files;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CookieServiceTest {

    private final CookieService service = new CookieService();

    @Test
    void returnsSingleMostActiveCookie() throws Exception {
        File file = createTempCsv(List.of(
                "cookie,timestamp",
                "A,2018-12-09T10:00:00+00:00",
                "A,2018-12-09T11:00:00+00:00",
                "B,2018-12-09T12:00:00+00:00"
        ));

        List<String> result =
                service.findMostActiveCookies(file, LocalDate.of(2018, 12, 9));

        assertEquals(List.of("A"), result);
    }

    @Test
    void returnsMultipleCookiesWhenTie() throws Exception {
        File file = createTempCsv(List.of(
                "cookie,timestamp",
                "A,2018-12-09T10:00:00+00:00",
                "B,2018-12-09T11:00:00+00:00"
        ));

        List<String> result =
                service.findMostActiveCookies(file, LocalDate.of(2018, 12, 9));

        assertEquals(List.of("A", "B"), result);
    }

    @Test
    void returnsEmptyListWhenNoCookiesForDate() throws Exception {
        File file = createTempCsv(List.of(
                "cookie,timestamp",
                "A,2018-12-08T10:00:00+00:00"
        ));

        List<String> result =
                service.findMostActiveCookies(file, LocalDate.of(2018, 12, 9));

        assertTrue(result.isEmpty());
    }

    private File createTempCsv(List<String> lines) throws Exception {
        File file = Files.createTempFile("cookies", ".csv").toFile();
        Files.write(file.toPath(), lines);
        return file;
    }
}
