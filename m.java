public class Employee {
    int employeeId;
    String name;
    double salary;

    static int employeeCount = 0;

    public Employee(int employeeId, String name, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
        employeeCount++;
    }

    public void displayEmployee() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println();
    }


    public static void displayEmployeeCount() {
        System.out.println("Total Employees: " + employeeCount);
    }

    public static void main(String[] args) {
        // Creating three employee objects
        Employee e1 = new Employee(101, "Alice", 50000.0);
        Employee e2 = new Employee(102, "Bob", 60000.0);
        Employee e3 = new Employee(103, "Charlie", 55000.0);

        // Displaying details of each employee
        e1.displayEmployee();
        e2.displayEmployee();
        e3.displayEmployee();

        Employee.displayEmployeeCount();
    }
}
