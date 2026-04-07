class Employee {
    int id;
    String name;
    double salary;
    String address;

    // Constructor
    Employee(int id, String name, double salary, String address) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.address = address;
    }
}

class Teacher extends Employee {
    String dept;
    int subjectCode;
    String subjectName;

    // Constructor
    Teacher(int id, String name, double salary, String address,
            String dept, int subjectCode, String subjectName) {

        super(id, name, salary, address);
        this.dept = dept;
        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
    }

    // Display method
    void display() {
        System.out.println("----- Teacher Details -----");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Address: " + address);
        System.out.println("Department: " + dept);
        System.out.println("Subject Code: " + subjectCode);
        System.out.println("Subject Name: " + subjectName);
    }
}

public class teacheremp {
    public static void main(String[] args) {

        Teacher t1 = new Teacher(
                1,
                "John",
                50000,
                "New York",
                "Computer Science",
                101,
                "Java Programming");

        t1.display();
    }
}
