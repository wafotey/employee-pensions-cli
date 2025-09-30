package edu.miu.cs489.pensions;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import edu.miu.cs489.pensions.data.DataStore;
import edu.miu.cs489.pensions.model.Employee;
import edu.miu.cs489.pensions.util.QuarterUtil;

public class App {
    private static final ObjectMapper MAPPER = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
            .enable(SerializationFeature.INDENT_OUTPUT);

    public static void main(String[] args) {
        if (args.length == 0) {
            printUsage();
            return;
        }

        switch (args[0]) {
            case "list-employees-json" -> listEmployeesJson();
            case "upcoming-enrollees-json" -> upcomingEnrolleesJson();
            default -> printUsage();
        }
    }

    private static void printUsage() {
        System.out.println("Usage: java -jar employee-pensions-cli.jar <command>\n" +
                "Commands:\n" +
                "  list-employees-json        Print all employees (with pension if any) as JSON,\n" +
                "                             sorted by yearly salary desc, last name asc.\n" +
                "  upcoming-enrollees-json    Print employees who will hit 3-year employment within\n" +
                "                             next quarter and are not enrolled, sorted by\n" +
                "                             employmentDate desc.");
    }

    private static void listEmployeesJson() {
        List<Employee> sorted = DataStore.getEmployees().stream()
                .sorted(Comparator
                        .comparing(Employee::getYearlySalary, Comparator.nullsLast(Comparator.naturalOrder())).reversed()
                        .thenComparing(Employee::getLastName, Comparator.nullsLast(Comparator.naturalOrder())))
                .collect(Collectors.toList());
        writeJson(sorted);
    }

    private static void upcomingEnrolleesJson() {
    LocalDate today = resolveToday();
        var range = QuarterUtil.nextQuarterRange(today);

        List<Employee> result = DataStore.getEmployees().stream()
                // not enrolled: either pensionPlan is null OR enrollmentDate is null
                .filter(e -> e.getPensionPlan() == null || e.getPensionPlan().getEnrollmentDate() == null)
                // compute 3-year anniversary date
                .filter(e -> {
                    LocalDate threeYearAnniv = e.getEmploymentDate().plusYears(3);
                    return !threeYearAnniv.isBefore(range.start()) && !threeYearAnniv.isAfter(range.end());
                })
                // sort by employmentDate desc
                .sorted(Comparator.comparing(Employee::getEmploymentDate).reversed())
                .collect(Collectors.toList());

        writeJson(result);
    }

    private static LocalDate resolveToday() {
        String override = System.getProperty("today");
        if (override != null && !override.isBlank()) {
            try {
                return LocalDate.parse(override);
            } catch (Exception ignored) {
                // fall back to system date on parse errors
            }
        }
        return LocalDate.now();
    }

    private static void writeJson(Object value) {
        try {
            String json = MAPPER.writeValueAsString(value);
            System.out.println(json);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
