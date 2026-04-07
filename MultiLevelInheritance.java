import java.util.Scanner;

class Person {
    String name;
    int age;

    void getPersonData(Scanner sc) {
        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter Age: ");
        age = sc.nextInt();
        sc.nextLine(); 
    }

    void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

// Parent class inheriting Person
class Employee extends Person {
    int empId;
    double salary;

    void getEmployeeData(Scanner sc) {
        System.out.print("Enter Employee ID: ");
        empId = sc.nextInt();

        System.out.print("Enter Salary: ");
        salary = sc.nextDouble();
    }

    void displayEmployee() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Salary: " + salary);
    }
}

// Child class inheriting Employee
class Manager extends Employee {
    String department;

    void getManagerData(Scanner sc) {
        sc.nextLine(); // Consume leftover newline
        System.out.print("Enter Department: ");
        department = sc.nextLine();
    }

    void displayManager() {
        System.out.println("Department: " + department);
    }
}

// Main class
public class MultiLevelInheritance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Manager m = new Manager();

        m.getPersonData(sc);
        m.getEmployeeData(sc);
        m.getManagerData(sc);

        System.out.println("\n--- Manager Details ---");
        m.displayPerson();
        m.displayEmployee();
        m.displayManager();

        sc.close();
    }
}