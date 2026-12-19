
import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        Employee employee = new FullTimeEmployee(
                "EMP003",
                "Pedro Reyes",
                new BigDecimal("17600")
        );

        PayrollCalculator calculator = new PayrollCalculator();

        try {

            BigDecimal grossSalary =
                    calculator.calculateGrossSalary(employee);

            BigDecimal totalDeductions =
                    calculator.calculateTotalDeductions(
                            new BigDecimal("1500"),
                            new BigDecimal("500")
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

            System.out.println("Employee: " + employee.getEmployeeName());
            System.out.println("Gross Salary: " + grossSalary);
            System.out.println("Total Deductions: " + totalDeductions);
            System.out.println("Net Salary: " + netSalary);
            System.out.println("Requires Review: " + requiresReview);

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "Payroll Validation Error: " + e.getMessage()
            );

        }
    }
}
