public class FullTimeEmployee extends Employee{
    private static final double basicSalary = 1000;
    private int employmentYears;

    public FullTimeEmployee(String name){
        super(name);
    }

    public void calculateSalary(){
        double salary = basicSalary + (employmentYears * 100);
        setSalary(salary);
    }

    public int getEmploymentYears(){
        return employmentYears;
    }

    public void setEmploymentYears(int years){
        employmentYears = years;
    }
}
