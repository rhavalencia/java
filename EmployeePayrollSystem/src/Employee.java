import java.math.BigDecimal;

class Employee {
    private String employeeName;
    private BigDecimal dailyRate;
    private int workingDays;

    public Employee(String employeeName, BigDecimal dailyRate, int workingDays){
        this.employeeName = employeeName;
        this.dailyRate = dailyRate;
        this.workingDays = workingDays;
    }

    public String getEmployeeName(){
        return employeeName;
    }

    public BigDecimal getDailyRate(){
        return dailyRate;
    }

    public int getWorkingDays(){
        return workingDays;
    }

}