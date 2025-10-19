package practise.programs;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Java8_14_GroupEmployeesByDepartment {
    static void main(String[] args) {
        List<EmployeeIndia> employees = Arrays.asList(
                new EmployeeIndia("Hafeez", "HR", 80000,1),
                new EmployeeIndia("Prasad", "IT", 200000,2),
                new EmployeeIndia("Manikanta", "HR", 45000,3),
                new EmployeeIndia("Anil", "IT", 160000,4),
                new EmployeeIndia("Deepu", "Sales", 70000,5)
        );
    Map<String, List<EmployeeIndia>> map = employees.stream()
            .collect(Collectors.groupingBy( e -> e.getDeptname()));

        System.out.println("map:"+map);
    }
}
class EmployeeIndia{
    String name;
    String deptname;
    int salary;
    int empId;

    public EmployeeIndia(String name, String deptname, int salary, int empId) {
        this.name = name;
        this.deptname = deptname;
        this.salary = salary;
        this.empId = empId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDeptname() {
        return deptname;
    }

    public void setDeptname(String deptname) {
        this.deptname = deptname;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    @Override
    public String toString() {
        return "EmployeeIndia{" +
                "name='" + name + '\'' +
                ", deptname='" + deptname + '\'' +
                ", salary=" + salary +
                ", empId=" + empId +
                '}';
    }
}