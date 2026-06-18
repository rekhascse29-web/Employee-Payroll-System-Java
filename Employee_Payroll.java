import java.util.Scanner;

class Employee {
    private String empId;
    private String name;
    private String department;
    private double salary;

    public Employee(String empId, String name, String department, double salary) {
        this.empId = empId;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getEmpId() {
        return empId;
    }

    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
            System.out.println("Salary updated successfully!");
        } else {
            System.out.println("Invalid salary!");
        }
    }

    public double getSalary() {
        return salary;
    }

    public void displayDetails() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }
}

public class PayrollSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine();

        Employee[] employees = new Employee[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details of employee " + (i + 1));

            System.out.print("ID: ");
            String id = sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Department: ");
            String dept = sc.nextLine();

            System.out.print("Salary: ");
            double sal = sc.nextDouble();
            sc.nextLine();

            employees[i] = new Employee(id, name, dept, sal);
        }

        boolean running = true;

        while (running) {
            System.out.println("\n1. Display Employee Details");
            System.out.println("2. Update Salary");
            System.out.println("3. View Salary");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    for (Employee e : employees) {
                        e.displayDetails();
                        System.out.println();
                    }
                    break;

                case 2:
                    System.out.print("Enter Employee ID: ");
                    String updateId = sc.nextLine();
                    boolean foundUpdate = false;

                    for (Employee e : employees) {
                        if (e.getEmpId().equals(updateId)) {
                            System.out.print("Enter new salary: ");
                            double newSal = sc.nextDouble();
                            sc.nextLine();
                            e.setSalary(newSal);
                            foundUpdate = true;
                            break;
                        }
                    }

                    if (!foundUpdate) {
                        System.out.println("Employee not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    String viewId = sc.nextLine();
                    boolean foundView = false;

                    for (Employee e : employees) {
                        if (e.getEmpId().equals(viewId)) {
                            System.out.println("Salary = " + e.getSalary());
                            foundView = true;
                            break;
                        }
                    }

                    if (!foundView) {
                        System.out.println("Employee not found!");
                    }
                    break;

                case 4:
                    running = false;
                    System.out.println("Program ended.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }
}