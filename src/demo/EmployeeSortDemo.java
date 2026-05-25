package demo;

import java.util.*;

class Employee {

    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return name + " : " + salary;
    }
}

public class EmployeeSortDemo {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(1, "Rahul", 70000),
                new Employee(2, "Neha", 50000),
                new Employee(3, "Amit", 90000)
        );

        employees.sort(
                (e1, e2) ->
                        Double.compare(e2.salary, e1.salary)
        );

        employees.forEach(System.out::println);
    }
}



// ClassName + @ + hashcode