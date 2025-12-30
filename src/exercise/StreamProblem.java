package exercise;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Employee {
    String name;
    String department;
    double salary;

    public Employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "{" + name + ", " + department + ", " + String.format("%.2f", salary) + "}";
    }
}

public class StreamProblem {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee("Alice", "HR", 60000.0),
                new Employee("Bob", "Engineering", 90000.0),
                new Employee("Charlie", "Finance", 75000.0),
                new Employee("David", "Engineering", 110000.0),
                new Employee("Eve", "HR", 65000.0)
        );

        // Your Stream Solution Goes Here
        Map<String, List<Employee>> result = processEmployees(employees);

        System.out.println(result);
    }

    public static Map<String, List<Employee>> processEmployees(List<Employee> employees) {

     
        // Implement your solution here using a single Stream pipeline.
        return employees.stream()
                .filter(employee -> employee.getDepartment().equals("Engineering"))
                .map(employee -> {
                    double sal = employee.getSalary() + (employee.getSalary() / 10);
                    return new Employee(employee.name, employee.department, sal);
                }).collect(Collectors.groupingBy(Employee::getDepartment));
    }
}