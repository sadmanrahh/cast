package com.quant.cast.cli;

import com.quant.cast.service.CookieService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.File;
import java.time.LocalDate;

@Component
public class CookieCommandLineRunner implements CommandLineRunner {

    private final CookieService cookieService;

    public CookieCommandLineRunner(CookieService cookieService) {
        this.cookieService = cookieService;
    }

    @Override
    public void run(String... args) throws Exception {

        File file = null;
        LocalDate date = null;

        for (int i = 0; i < args.length; i++) {
            if ("-f".equals(args[i]) && i + 1 < args.length) {
                file = new File(args[++i]);
            } else if ("-d".equals(args[i]) && i + 1 < args.length) {
                date = LocalDate.parse(args[++i]);
            } else if (args[i].startsWith("-f=")) {
                file = new File(args[i].substring(3));
            } else if (args[i].startsWith("-d=")) {
                date = LocalDate.parse(args[i].substring(3));
            }
        }

        if (file == null || date == null) {
            throw new IllegalArgumentException(
                    "Usage: -f <csv_file> -d <yyyy-MM-dd>"
            );
        }

        cookieService.findMostActiveCookies(file, date)
                .forEach(System.out::println);
    }
}
