package newRecords;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class EmployeesRecordsTest {

    public static void main(String[] args) {
        Employees emp1 = new Employees(123L, "Test", "Physics");
        Employees emp2 = new Employees(124L, "Abest", "Physics");
        List<Employees> employees = new ArrayList<>();
        employees.add(emp1);
        employees.add(emp2);
        employees.forEach(System.out::println);
        System.out.println("Name:: " + emp1.name());
        System.out.println("Employees:: " + emp1.toString());
        System.out.println("Emp1 == Emp2:: " + emp1.equals(emp2));

       Comparator<Employees> comparator = Comparator.comparing(Employees::name);
       employees.sort(comparator);
       employees.forEach(System.out::println);

        Employees emp3 = new Employees(125L, null, "Physics");
        employees.add(null);
        Comparator<Employees> comparatorNullSafe =
                Comparator.nullsLast(Comparator.comparing(Employees::name));
        employees.sort(comparatorNullSafe);
        employees.forEach(System.out::println);

        employees.add(emp3);


    }
}
