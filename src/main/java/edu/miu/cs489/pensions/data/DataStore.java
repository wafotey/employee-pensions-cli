package edu.miu.cs489.pensions.data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import edu.miu.cs489.pensions.model.Employee;
import edu.miu.cs489.pensions.model.PensionPlan;

public final class DataStore {
    private static final List<Employee> EMPLOYEES;

    static {
        List<Employee> list = new ArrayList<>();
        // Row 1: Daniel Agar, 105,945.50, 2023-01-17, plan EX1089, enrollmentDate null, contribution null
        list.add(new Employee(
                1L,
                "Daniel",
                "Agar",
                LocalDate.parse("2023-01-17"),
                new BigDecimal("105945.50"),
                new PensionPlan("EX1089", null, null)
        ));

        // Row 2: Benard Shaw, 197,750.00, 2022-09-03, enrollment 2025-09-03, monthly 100.00
        list.add(new Employee(
                2L,
                "Benard",
                "Shaw",
                LocalDate.parse("2022-09-03"),
                new BigDecimal("197750.00"),
                new PensionPlan(null, LocalDate.parse("2025-09-03"), new BigDecimal("100.00"))
        ));

        // Row 3: Carly Agar, 842,000.75, 2014-05-16, plan SM2307, enrollment 2017-05-17, monthly 1,555.50
        list.add(new Employee(
                3L,
                "Carly",
                "Agar",
                LocalDate.parse("2014-05-16"),
                new BigDecimal("842000.75"),
                new PensionPlan("SM2307", LocalDate.parse("2017-05-17"), new BigDecimal("1555.50"))
        ));

        // Row 4: Wesley Schneider, 74,500.00, 2023-07-21, no plan
        list.add(new Employee(
                4L,
                "Wesley",
                "Schneider",
                LocalDate.parse("2023-07-21"),
                new BigDecimal("74500.00"),
                null
        ));

        // Row 5: Anna Wiltord, 85,750.00, 2023-03-15, no plan
        list.add(new Employee(
                5L,
                "Anna",
                "Wiltord",
                LocalDate.parse("2023-03-15"),
                new BigDecimal("85750.00"),
                null
        ));

        // Row 6: Yosef Tesfalem, 100,000.00, 2024-10-31, no plan
        list.add(new Employee(
                6L,
                "Yosef",
                "Tesfalem",
                LocalDate.parse("2024-10-31"),
                new BigDecimal("100000.00"),
                null
        ));

         // Row 6: Yosef Tesfalem, 100,000.00, 2024-10-31, no plan
        list.add(new Employee(
                6L,
                "Yosef",
                "Tesfalem",
                LocalDate.parse("2026-10-31"),
                new BigDecimal("100000.00"),
                null
        ));

         // Row 6: Yosef Tesfalem, 100,000.00, 2024-10-31, no plan
        list.add(new Employee(
                6L,
                "Yosef",
                "Tesfalem",
                LocalDate.parse("2027-10-31"),
                new BigDecimal("100000.00"),
                null
        ));

        EMPLOYEES = Collections.unmodifiableList(list);
    }

    private DataStore() {}

    public static List<Employee> getEmployees() {
        return EMPLOYEES;
    }
}
