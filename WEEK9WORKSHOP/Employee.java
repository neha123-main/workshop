package WEEK9WORKSHOP;



public class Employee
{
    int employeeId;
    String name;
    double basicSalary;

    
    Employee(int EmployeeId, String name, double basicSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    
    double calculateBonus() {
        return basicSalary * 0.10;
    }

    
    void displayEmployee() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
    }
}
