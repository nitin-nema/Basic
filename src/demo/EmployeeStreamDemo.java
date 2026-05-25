package demo;

import java.util.*;
import java.util.stream.Collectors;

class Employee {

    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return name + " - " + salary;
    }
}

public class EmployeeStreamDemo {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(

                new Employee(1, "Rahul", 70000),
                new Employee(2, "Neha", 50000),
                new Employee(3, "Amit", 90000),
                new Employee(4, "Pooja", 40000)
        );

        List<String> result =
                employees.stream()

                        .filter(emp -> emp.salary > 60000)

                        .sorted((e1, e2) ->
                                Double.compare(e2.salary, e1.salary))

                        .map(emp -> emp.name.toUpperCase())

                        .collect(Collectors.toList());

        System.out.println(result);
    }
}