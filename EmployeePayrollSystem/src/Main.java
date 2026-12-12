
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        PayrollCalculator calculator = new PayrollCalculator();

        Employee employee1 = new FullTimeEmployee(
                "EMP001",
                "Juan",
                new BigDecimal("30000"));

        Employee employee2 = new PartTimeEmployee(
                "EMP002",
                "Maria",
                new BigDecimal("150"),
                80);

        System.out.println(calculator.calculatePayroll(employee1));
        System.out.println(calculator.calculatePayroll(employee2));
    }
}
