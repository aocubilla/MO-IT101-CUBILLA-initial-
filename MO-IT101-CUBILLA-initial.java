import java.util.Scanner;

class Employee {
    String id;
    String name;
    double rate;

    Employee(String id, String name, double rate) {
        this.id = id;
        this.name = name;
        this.rate = rate;
    }
}

public class MotorPHPayroll {
    static Employee[] employees = new Employee[100];
    static int count = 0;
    static Scanner sc = new Scanner(System.in);

    public static void addEmployee() {
        System.out.print("Enter Employee ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Hourly Rate: ");
        double rate = sc.nextDouble();
        sc.nextLine();

        employees[count] = new Employee(id, name, rate);
        count++;

        System.out.println("Employee added!\n");
    }

    public static void viewEmployees() {
        if (count == 0) {
            System.out.println("No employees found.\n");
            return;
        }

        for (int i = 0; i < count; i++) {
            System.out.println("ID: " + employees[i].id +
                               ", Name: " + employees[i].name +
                               ", Rate: " + employees[i].rate);
        }
        System.out.println();
    }

    public static void computeSalary() {
        System.out.print("Enter Employee Index (0-" + (count-1) + "): ");
        int index = sc.nextInt();
        sc.nextLine();

        if (index < 0 || index >= count) {
            System.out.println("Invalid employee.\n");
            return;
        }

        System.out.print("Enter hours worked: ");
        double hours = sc.nextDouble();
        sc.nextLine();

        double salary = hours * employees[index].rate;

        System.out.println("Salary: " + salary + "\n");
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Compute Salary");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    viewEmployees();
                    break;
                case 3:
                    computeSalary();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice\n");
            }
        }
    }
}