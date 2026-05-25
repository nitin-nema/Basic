package demo;

import java.util.*;
import java.util.stream.Collectors;

class Employee {

    String name;
    String department;

    Employee(String name, String department) {
        this.name = name;
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }
}

public class GroupByDemo {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(

                new Employee("Rahul", "IT"),
                new Employee("Neha", "HR"),
                new Employee("Amit", "IT"),
                new Employee("Pooja", "Finance")
        );

        Map<String, Long> result =

                employees.stream()

                        .collect(Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.counting()
                        ));

        System.out.println(result);
    }
}