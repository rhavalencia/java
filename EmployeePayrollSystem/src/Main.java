
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        Employee employee = new Employee(
            "John Doe",
            new BigDecimal("800.00"),
            22
        );

        PayrollCalculator calculator = new PayrollCalculator();

        BigDecimal taxDeduction = new BigDecimal("1500.00");
        BigDecimal otherDeductions = new BigDecimal("500.00");

        BigDecimal grossSalary =
            calculator.calculateGrossSalary(employee);

        BigDecimal totalDeductions =
            calculator.calculateTotalDeductions(
                taxDeduction,
                otherDeductions
            );

        BigDecimal netSalary =
            calculator.calculateNetSalary(
                grossSalary,
                totalDeductions
            );

        boolean requiresReview =
            calculator.requiresReview(
                grossSalary,
                totalDeductions
            );

        System.out.println("Gross Salary: " + grossSalary);
        System.out.println("Total Deductions: " + totalDeductions);
        System.out.println("Net Salary: " + netSalary);
        System.out.println("Requires Review: " + requiresReview);
    }
}
