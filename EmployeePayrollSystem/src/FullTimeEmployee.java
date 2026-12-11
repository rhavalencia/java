import java.math.BigDecimal;

class FullTimeEmployee extends Employee{
    private final BigDecimal monthlySalary;
    
    public FullTimeEmployee(String employeeId, String employeeName, BigDecimal monthlySalary){
        super(employeeId, employeeName);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public BigDecimal calculateSalary(){
        return monthlySalary;
    }
}