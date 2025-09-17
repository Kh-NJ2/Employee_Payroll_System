abstract class Employee{
    private String name;
    private double salary;

    Employee(String name) {
        this.name = name;
    }

    void setSalary(double salary){
        this.salary = salary;
    }

    String getName(){
        return name;
    }
    
    double getSalary(){
        return salary;
    }

    abstract void calculateSalary();
}