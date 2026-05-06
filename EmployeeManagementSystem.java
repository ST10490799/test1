/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.employeemanagementsystem;

/**
 *
 * @author avela
 */
import java.util.Date;

// Enum for Employee Types
enum EmployeeType {
    FULL_TIME, PART_TIME, CONTRACT
}

// Employee Interface
interface Employee {
    void work();
}

// Abstract Class for Employee interface
abstract class AbstractEmployee implements Employee {
    protected String name;
    protected double salary;
    protected Date hireDate;
    protected EmployeeType type;

    public AbstractEmployee(String name, double salary, Date hireDate, EmployeeType type) {
        this.name = name;
        this.salary = salary;
        this.hireDate = hireDate;
        this.type = type;
    }

  
    public abstract void work();

    public double calculateBonus() {
        return salary * 0.15;
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + (int)salary);
        System.out.println("Hire Date: " + hireDate);
    }

    public String getName() {
        return name;
    }

    public EmployeeType getType() {
        return type;
    }
}

// Subclasses
class FullTimeEmployee extends AbstractEmployee {
    public FullTimeEmployee(String name, double salary, Date hireDate) {
        super(name, salary, hireDate, EmployeeType.FULL_TIME);
    }

    @Override
    public void work() {
        System.out.println(name + " is working full-time.");
    }

    @Override
    public double calculateBonus() {
        return 12000.0;
    }
}

class PartTimeEmployee extends AbstractEmployee {
    public PartTimeEmployee(String name, double salary, Date hireDate) {
        super(name, salary, hireDate, EmployeeType.PART_TIME);
    }

    @Override
    public void work() {
        System.out.println(name + " is working part-time.");
    }

    @Override
    public double calculateBonus() {
        return 7500.0;
    }
}

class ContractEmployee extends AbstractEmployee {
    public ContractEmployee(String name, double salary, Date hireDate) {
        super(name, salary, hireDate, EmployeeType.CONTRACT);
    }

    @Override
    public void work() {
        System.out.println(name + " is working on contract.");
    }

    @Override
    public double calculateBonus() {
        return 10500.0;
    }
}

// Main Class
public class EmployeeManagementSystem {
    
    public static void main(String[] args) {
        try {
            Date hireDate = new Date(2026, 2, 29);
            
            Employee[] employees = new Employee[3];
            employees[0] = new FullTimeEmployee("Brooklyn", 80000, hireDate);
            employees[1] = new PartTimeEmployee("Kyla", 50000, hireDate);
            employees[2] = new ContractEmployee("Sam", 70000, hireDate);
            
            System.out.println("=== Employee Management System ===\n");
            
            for (Employee emp : employees) {
                emp.work();
                
                if (emp instanceof AbstractEmployee abstractEmp) {
                    double bonus = abstractEmp.calculateBonus();
                    System.out.println("Bonus: " + bonus);
                    abstractEmp.displayInfo();
                }
                System.out.println();
            }
            
        } catch (Exception e) {
            System.err.println("An error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}