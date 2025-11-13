//import java.util.Arrays;
//import java.util.List;
//
//class Employee {
//    String name;
//    String gender;
//    int experience;
//
//    Employee(String name, String gender, int experience) {
//        this.name = name;
//        this.gender = gender;
//        this.experience = experience;
//    }
//
//    @Override
//    public String toString() {
//        return name + " (" + gender + ", " + experience + " yrs)";
//    }
//}
//
//public class Main2 {
//    public static void main(String[] args) {
//
//        List<Employee> employees = Arrays.asList(
//                new Employee("Anita", "Female", 7),
//                new Employee("Raj", "Male", 8),
//                new Employee("Riya", "Female", 4),
//                new Employee("Amit", "Male", 6)
//        );
//        List<Employee> filtered = employees.stream()               // convert list to stream
//                .filter(e -> e.gender.equalsIgnoreCase("female")  // gender = Female
//                        && e.experience > 5)                     // experience > 5
//                .toList();                                        // collect back to list
//
//        // Print the filtered employees
//        filtered.forEach(System.out::println);
//    }
//}
