package demo;

import java.util.*;

class Employee {

    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class MaxSalaryDemo {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(

                new Employee("Rahul", 50000),
                new Employee("Amit", 90000),
                new Employee("Neha", 75000)
        );

        Employee maxSalaryEmployee =

                employees.stream()

                        .max((e1, e2) ->
                                Double.compare(e1.salary, e2.salary))

                        .get();

        System.out.println(maxSalaryEmployee.name);
    }
}