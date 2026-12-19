import java.math.BigDecimal;
import java.util.Objects;

public class PartTimeEmployee extends Employee {

    private final BigDecimal hourlyRate;
    private final int hoursWorked;

    public PartTimeEmployee(
            String employeeId,
            String employeeName,
            BigDecimal hourlyRate,
            int hoursWorked) {

        super(employeeId, employeeName);

        Objects.requireNonNull(
                hourlyRate,
                "Hourly rate cannot be null."
        );

        if (hourlyRate.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Hourly rate must be greater than zero."
            );
        }

        if (hoursWorked < 0) {
            throw new IllegalArgumentException(
                    "Hours worked cannot be negative."
            );
        }

        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public BigDecimal calculateSalary() {
        return hourlyRate.multiply(
                BigDecimal.valueOf(hoursWorked)
        );
    }

    
}