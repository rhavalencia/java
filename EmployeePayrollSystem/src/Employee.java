import java.math.BigDecimal;
import java.util.Objects;

public abstract class Employee {
    private final String employeeId;
    private final String employeeName;

    public Employee(String employeeId, String employeeName) {
        Objects.requireNonNull(
                employeeId,
                "Employee ID cannot be null.");

        Objects.requireNonNull(
                employeeName,
                "Employee Name cannot be null.");

        if (employeeId.isBlank()) {
            throw new IllegalArgumentException(
                    "Employee ID cannot be blank.");
        }

        if (employeeName.isBlank()) {
            throw new IllegalArgumentException(
                    "Employee name cannot be blank.");
        }
        
        this.employeeId = employeeId;
        this.employeeName = employeeName;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public abstract BigDecimal calculateSalary();
}