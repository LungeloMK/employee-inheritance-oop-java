
package employeetest;

public class EmployeeTest {
    public static void main(String[] args) {
        Manager mgr = new Manager("Rose", 90000, "HR");
        Engineer eng = new Engineer("Jack", 80000, "Software");

        System.out.println("Manager Details:");
        mgr.displayDetails();

        System.out.println("\nEngineer Details:");
        eng.displayDetails();
    }
}
