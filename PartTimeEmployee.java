public class PartTimeEmployee extends Employee{
    private int hours;
    private double wage;

    public PartTimeEmployee(String name, int hours, double wage){
        super(name);
        this.hours = hours;
        this.wage = wage;
    }

    public void calculateSalary(){
        double salary = hours * wage;
        setSalary(salary);
    }

    public void setHours(int hours){
        this.hours = hours;
    }

    public void setWage(double wage){
        this.wage = wage;
    }

    public int getHours(){
        return hours;
    }

    public double getWage(){
        return wage;
    }

}
