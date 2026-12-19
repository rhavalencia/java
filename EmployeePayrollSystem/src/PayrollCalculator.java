
import java.math.BigDecimal;
import java.util.Objects;

class PayrollCalculator {

    public BigDecimal calculateGrossSalary(Employee employee) {

        Objects.requireNonNull(
                employee,
                "Employee cannot be null."
        );

        return employee.calculateSalary();
    }

    public BigDecimal calculateTotalDeductions(
            BigDecimal taxDeduction,
            BigDecimal otherDeductions) {

        Objects.requireNonNull(
                taxDeduction,
                "Tax deduction cannot be null."
        );

        Objects.requireNonNull(
                otherDeductions,
                "Other deductions cannot be null."
        );

        if (taxDeduction.compareTo(BigDecimal.ZERO) < 0
                || otherDeductions.compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException(
                    "Deductions cannot be negative."
            );
        }

        return taxDeduction.add(otherDeductions);
    }

    public BigDecimal calculateNetSalary(
            BigDecimal grossSalary,
            BigDecimal totalDeductions) {

        Objects.requireNonNull(
                grossSalary,
                "Gross salary cannot be null."
        );

        Objects.requireNonNull(
                totalDeductions,
                "Total deductions cannot be null."
        );

        if (grossSalary.compareTo(BigDecimal.ZERO) < 0
                || totalDeductions.compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException(
                    "Gross salary and deductions cannot be negative."
            );
        }

        return grossSalary.subtract(totalDeductions);
    }

    public boolean requiresReview(
            BigDecimal grossSalary,
            BigDecimal totalDeductions) {

        Objects.requireNonNull(
                grossSalary,
                "Gross salary cannot be null."
        );

        Objects.requireNonNull(
                totalDeductions,
                "Total deductions cannot be null."
        );

        if (grossSalary.compareTo(BigDecimal.ZERO) < 0
                || totalDeductions.compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException(
                    "Gross salary and deductions cannot be negative."
            );
        }

        return totalDeductions.compareTo(grossSalary) > 0;
    }
}
