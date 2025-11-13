import java.util.*;
import java.util.stream.*;

class Student {
    String name;
    int grade;

    Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    @Override
    public String toString() {
        return name + " (" + grade + ")";
    }
}

public class Main1 {
    public static void main(String[] args) {

        List<Student> students = Arrays.asList(
                new Student("Raj", 80),
                new Student("Ravi", 45),
                new Student("Kiran", 60),
                new Student("Anita", 30)
        );

        // Filter students with grade >= 50
        List<Student> passed = students.stream()
                .filter(s -> s.grade >= 50)
                .toList();

        // Print the filtered students
        passed.forEach(System.out::println);
    }
}
