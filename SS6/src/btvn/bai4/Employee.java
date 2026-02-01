package btvn.bai4;

import java.math.BigDecimal;
import java.util.Scanner;

public class Employee {
    private String employeeId;
    private String nameEmployee;
    private BigDecimal salary;

    public Employee() {
    }

    public Employee(String employeeId, String nameEmployee, BigDecimal salary) {
        this.employeeId = employeeId;
        this.nameEmployee = nameEmployee;
        this.salary = salary;
    }

    public Employee(String employeeId, String nameEmployee) {
        this.employeeId = employeeId;
        this.nameEmployee = nameEmployee;
    }


    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getNameEmployee() {
        return nameEmployee;
    }

    public void setNameEmployee(String nameEmployee) {
        this.nameEmployee = nameEmployee;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }

    public void display(){
        System.out.println("Id: "+employeeId);
        System.out.println("Name: "+nameEmployee);
        System.out.println("Slary: "+salary);
        System.out.println("");
    }

    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee("E001","John Doe");
        Employee e3 = new Employee("E002","Hoan Lon",new BigDecimal("5000.0"));
        e1.display();
        e2.display();
        e3.display();

    }
}
