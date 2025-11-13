import java.util.Arrays;
import java.util.List;

class Employee {
    String name;
    String department;
    double salary;

    Employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return name + " (" + department + ", " + salary + ")";
    }
}
public class Main3 {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Anita", "IT", 60000),
                new Employee("Raj", "HR", 45000),
                new Employee("Amit", "IT", 70000),
                new Employee("Riya", "IT", 50000)
        );
        List<Employee> namesStartingWithA = employees.stream()
                .filter(e -> e.name.startsWith("A"))
                .toList();

        namesStartingWithA.forEach(System.out::println);
        double totalSalary = employees.stream()
                .filter(e -> e.department.equalsIgnoreCase("IT") && e.salary > 50000)
                .mapToDouble(e -> e.salary)   // map to salary values
                .sum();                       // calculate sum

        System.out.println("Total salary of IT employees with salary > 50,000: " + totalSalary);
    }
}