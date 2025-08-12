# Employee Inheritance (OOP in Java)

##  Overview
This Java program demonstrates **inheritance** and **polymorphism** by defining a base class `Employee` and derived classes `Manager` and `Engineer`.  
Each derived class adds extra fields and overrides the method to display employee details.

---

##  Features
- Base class `Employee` with `name` and `salary`.
- Derived classes `Manager` (adds department) and `Engineer` (adds specialty).
- Overridden methods to display full details.
- Demonstrates OOP concepts: inheritance, method overriding, and polymorphism.

---

##  Technologies Used
- **Java** (JDK 8 or higher)

---

##  Code

### Employee.java
```java
public class Employee {
    protected String name;
    protected double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Salary: $" + salary);
    }
}
