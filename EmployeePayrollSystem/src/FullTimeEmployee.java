import java.math.BigDecimal;
import java.util.Objects;

class FullTimeEmployee extends Employee {
    private final BigDecimal monthlySalary;

    public FullTimeEmployee(String employeeId, String employeeName, BigDecimal monthlySalary) {
        super(employeeId, employeeName);

        Objects.requireNonNull(
                monthlySalary,
                "Monthly salary cannot be null.");

        if (monthlySalary.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Monthly salary must be greater than zero.");
        }

        this.monthlySalary = monthlySalary;
    }

    @Override
    public BigDecimal calculateSalary() {
        return monthlySalary;
    }
}