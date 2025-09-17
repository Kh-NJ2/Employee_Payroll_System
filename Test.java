public class Test {
    public static void main(String[] args){
        String name = "Ahmed";
        int hours = 30;
        double wage = 25;
        double wage2 = 20;
        int years = 2;

        FullTimeEmployee e1 = new FullTimeEmployee(name);
        e1.setEmploymentYears(years);
        e1.calculateSalary();
        double e1Salary = e1.getSalary();
        System.out.println("First Employee Salary = " + e1Salary);

        PartTimeEmployee e2 = new PartTimeEmployee(name, hours, wage);
        e2.setWage(wage);
        e2.calculateSalary();
        double e2Salary = e2.getSalary();
        System.out.println("Second Employee Salary = " + e2Salary);

        e2.setWage(wage2);
        e2.calculateSalary();
        e2Salary = e2.getSalary();
        System.out.println("Second Employee Salary = " + e2Salary);

    }
}
