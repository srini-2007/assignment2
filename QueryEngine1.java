package assignment;

import java.util.*;
import java.util.stream.*;

class Employee {
    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + department + " | " + salary;
    }
}

public class QueryEngine1 {
    public static void main(String[] args) {
        // Step 1: Create Employee "table"
        List<Employee> employees = Arrays.asList(
            new Employee(1, "Alice", "HR", 60000),
            new Employee(2, "Bob", "IT", 75000),
            new Employee(3, "Charlie", "Finance", 50000),
            new Employee(4, "David", "IT", 80000),
            new Employee(5, "Eva", "HR", 45000)
        );

        // SELECT * FROM Employee
        System.out.println("---- SELECT * FROM Employee ----");
        employees.stream().forEach(System.out::println);

        // SELECT name, salary FROM Employee WHERE salary > 50000
        System.out.println("\n---- SELECT name, salary WHERE salary > 50000 ----");
        employees.stream()
                 .filter(e -> e.salary > 50000)
                 .map(e -> e.name + " | " + e.salary)
                 .forEach(System.out::println);

        // SELECT * FROM Employee ORDER BY salary DESC
        System.out.println("\n---- ORDER BY salary DESC ----");
        employees.stream()
                 .sorted((e1, e2) -> Double.compare(e2.salary, e1.salary))
                 .forEach(System.out::println);

        // SELECT department, AVG(salary) FROM Employee GROUP BY department
        System.out.println("\n---- GROUP BY department (AVG salary) ----");
        employees.stream()
                 .collect(Collectors.groupingBy(
                     e -> e.department,
                     Collectors.averagingDouble(e -> e.salary)
                 ))
                 .forEach((dept, avgSal) ->
                     System.out.println(dept + " | " + avgSal));

        // SELECT COUNT(*) FROM Employee
        System.out.println("\n---- COUNT(*) ----");
        long count = employees.stream().count();
        System.out.println("Total Employees: " + count);
    }
}
