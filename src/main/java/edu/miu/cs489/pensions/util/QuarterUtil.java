package edu.miu.cs489.pensions.util;

import java.time.LocalDate;

public final class QuarterUtil {
    private QuarterUtil() {}

    public static record QuarterRange(LocalDate start, LocalDate end) {}

    public static QuarterRange nextQuarterRange(LocalDate today) {
        int month = today.getMonthValue();
        int year = today.getYear();
        int nextQuarterStartMonth;

        if (month <= 3) { // Q1 -> next Q2
            nextQuarterStartMonth = 4;
        } else if (month <= 6) { // Q2 -> Q3
            nextQuarterStartMonth = 7;
        } else if (month <= 9) { // Q3 -> Q4
            nextQuarterStartMonth = 10;
        } else { // Q4 -> next year's Q1
            nextQuarterStartMonth = 1;
            year += 1;
        }

        LocalDate start = LocalDate.of(year, nextQuarterStartMonth, 1);
        LocalDate end = start.plusMonths(3).minusDays(1);
        return new QuarterRange(start, end);
    }
}
