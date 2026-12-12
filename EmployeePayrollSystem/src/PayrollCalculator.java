import java.math.BigDecimal;
import java.util.Objects;

class PayrollCalculator {

    public BigDecimal calculatePayroll(Employee employee) {

        Objects.requireNonNull(
                employee,
                "Employee cannot be null.");

        return employee.calculateSalary();
    }
    // public BigDecimal calculateGrossSalary(Employee employee) {
    // return employee.getDailyRate()
    // .multiply(BigDecimal.valueOf(employee.getWorkingDays()));
    // }

    // public BigDecimal calculateTotalDeductions(
    // BigDecimal taxDeduction,
    // BigDecimal otherDeductions) {
    // return taxDeduction.add(otherDeductions);
    // }

    // public BigDecimal calculateNetSalary(
    // BigDecimal grossSalary,
    // BigDecimal totalDeductions) {
    // return grossSalary.subtract(totalDeductions);
    // }

    // public boolean requiresReview(
    // BigDecimal grossSalary,
    // BigDecimal totalDeductions) {
    // return totalDeductions.compareTo(grossSalary) > 0;
    // }
}