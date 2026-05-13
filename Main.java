interface Employee {
    double calculateSalary(double baseSalary);
}

class Manager implements Employee {

    @Override
    public double calculateSalary(double baseSalary) {
        return baseSalary * 1.5;
    }
}

class Developer implements Employee {

    @Override
    public double calculateSalary(double baseSalary) {
        return baseSalary * 1.2;
    }
}

class Tester implements Employee {

    @Override
    public double calculateSalary(double baseSalary) {
        return baseSalary * 1.1;
    }
}

class SalaryCalculator {

    public double calculate(Employee employee, double baseSalary) {
        return employee.calculateSalary(baseSalary);
    }
}

public class Main {

    public static void main(String[] args) {

        SalaryCalculator calculator = new SalaryCalculator();

        Employee manager = new Manager();
        Employee developer = new Developer();
        Employee tester = new Tester();

        System.out.println("Manager salary: "
                + calculator.calculate(manager, 1000));

        System.out.println("Developer salary: "
                + calculator.calculate(developer, 1000));

        System.out.println("Tester salary: "
                + calculator.calculate(tester, 1000));
    }
}