package practise.programs;

import java.util.*;
import java.util.stream.Collectors;

class Employee {
    String name;
    String deptName;
    int salary;

    public String getDeptName() {
        return deptName;
    }

    public Employee(String name, String deptName, int salary) {
        this.name = name;
        this.deptName = deptName;
        this.salary = salary;
    }


    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }
    public String getName() { return name; }
    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }
}


public class Java8_15_EmpMaxSalaryPerDept {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Anil", 60000),
                new Employee("Deepu", 45000),
                new Employee("Prasad", 70000)
        );

        List<String> richEmployees = employees.stream()
                .filter(e -> e.getSalary() > 50000)     // keep only salary > 50k
                .map(Employee::getName)                 // get only names
                .map(String::toUpperCase)               // convert names to uppercase
                .collect(Collectors.toList());          // collect as list
        System.out.println(richEmployees); // [ALICE, CHARLIE]

        List<Employee> emp = Arrays.asList(
                new Employee("Anil","HR,", 60000),
                new Employee("Deepu","IT", 45000),
                new Employee("Prasad","IT", 70000),
                new Employee("Anil","HR", 80000),
                new Employee("Deepu","IT", 4000),
                new Employee("Prasad","IT", 7000)
        );
        Map<String, Optional<Employee>> map = emp.stream()
                .collect(Collectors
                        .groupingBy(Employee::getDeptName,Collectors.maxBy(Comparator.comparing(Employee :: getSalary))));

        System.out.println("map per dept:"+map);


        // Using collectingAndThen and directly returns Employee (not Optional<Employee>)
        Map<String, Employee> maxSalaryByDept = emp.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDeptName,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparing(Employee::getSalary)),
                                Optional::get   // unwrap Optional
                        )
                ));

        maxSalaryByDept.forEach((dept, e) ->
                System.out.println(dept + " -> " + e)
        );
    }
}