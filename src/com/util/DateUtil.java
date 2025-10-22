package com.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class DateUtil {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static LocalDate parseDate(String dateStr) {
        return LocalDate.parse(dateStr, FORMATTER);
    }

    public static String formatDate(LocalDate date) {
        return date.format(FORMATTER);
    }

    public static long daysBetween(LocalDate start, LocalDate end) {
        return ChronoUnit.DAYS.between(start, end);
    }

    public static int monthsBetween(LocalDate start, LocalDate end) {
        return (int) Math.ceil(daysBetween(start, end) / 30.0);
    }

    public static boolean isWithinDays(LocalDate date, int days) {
        LocalDate futureDate = LocalDate.now().plusDays(days);
        return date.isAfter(LocalDate.now()) && date.isBefore(futureDate);
    }
}
