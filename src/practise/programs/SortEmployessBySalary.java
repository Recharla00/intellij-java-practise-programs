package practise.programs;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortEmployessBySalary {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", 60000),
                new Employee("Bob", 45000),
                new Employee("Charlie", 75000)
        );
        System.out.println(" Using Classic Comparator ");
        // Ascending by salary
        Collections.sort(employees, new Comparator<Employee>() {
            public int compare(Employee e1, Employee e2) {
                return Double.compare(e1.getSalary(), e2.getSalary());
            }
        });
        System.out.println("Ascending: " + employees);
        // Descending by salary
        Collections.sort(employees, new Comparator<Employee>() {
            public int compare(Employee e1, Employee e2) {
                return Double.compare(e2.getSalary(), e1.getSalary());
            }
        });
        System.out.println("Descending: " + employees);

        // Using Java 8 Lambda (Cleaner)
        System.out.println("\n Using Java 8 Lambda (Cleaner) ");
        // Ascending
        employees.sort((e1, e2) -> Double.compare(e1.getSalary(), e2.getSalary()));
        System.out.println("Ascending: " + employees);
        // Descending
        employees.sort((e1, e2) -> Double.compare(e2.getSalary(), e1.getSalary()));
        System.out.println("Descending: " + employees);

        // Using Comparator.comparing() (Best for interviews 🚀)
        System.out.println("\n Using Comparator.comparing() (Best for interviews \uD83D\uDE80)");
        // Ascending
        employees.sort(Comparator.comparing(Employee::getSalary));
        System.out.println("Ascending: " + employees);
        // Descending
        employees.sort(Comparator.comparing(Employee::getSalary).reversed());
        System.out.println("Descending: " + employees);
    }
}

//class Employee {
//    String name;
//    double salary;
//
//    Employee(String name, double salary) {
//        this.name = name;
//        this.salary = salary;
//    }
//
//    public String getName() { return name; }
//    public double getSalary() { return salary; }
//
//    @Override
//    public String toString() {
//        return name + " (" + salary + ")";
//    }
//}