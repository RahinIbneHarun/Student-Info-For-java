class Employee {
    private int id;
    private String name;
    private String designation;
    private double salary;
    private int joiningYear;

    // Constructor
    public Employee(int id, String name, String designation, double salary, int joiningYear) {
        this.id = id;
        this.name = name;
        this.designation = designation;
        this.salary = salary;
        this.joiningYear = joiningYear;
    }

    // Show employee details
    public void showDetails() {
        System.out.println("ID          : " + id);
        System.out.println("Name        : " + name);
        System.out.println("Designation : " + designation);
        System.out.println("Salary      : $" + salary);
        System.out.println("Joining Year: " + joiningYear);
        System.out.println("-------------------------------");
    }

    // Apply increment based on designation
    public void applyIncrement() {
        double percentage;
        
        // If-else logic for increment
        if (designation.equalsIgnoreCase("Software Engineer")) {
            percentage = 10;
        } else if (designation.equalsIgnoreCase("Team Lead")) {
            percentage = 8;
        } else if (designation.equalsIgnoreCase("Manager")) {
            percentage = 12;
        } else {
            percentage = 5; // default increment
        }

        double increment = salary * (percentage / 100);
        System.out.println(name + "'s previous salary: $" + salary);
        System.out.println("Increment (" + percentage + "%): $" + increment);
        salary += increment;
        System.out.println(name + "'s updated salary: $" + salary);
        System.out.println("-------------------------------");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        // Create employees
        Employee e1 = new Employee(101, "Rahin", "Software Engineer", 50000, 2022);
        Employee e2 = new Employee(102, "Nahid", "Team Lead", 70000, 2021);
        Employee e3 = new Employee(103, "Tania", "Manager", 90000, 2020);
        Employee e4 = new Employee(104, "Ali", "Intern", 30000, 2023);

        // Show initial details
        e1.showDetails();
        e2.showDetails();
        e3.showDetails();
        e4.showDetails();

        // Apply increments using if-else rules
        e1.applyIncrement();
        e2.applyIncrement();
        e3.applyIncrement();
        e4.applyIncrement();

        // Show final details
        System.out.println("\nFinal details after increments:\n");
        e1.showDetails();
        e2.showDetails();
        e3.showDetails();
        e4.showDetails();
    }
}
