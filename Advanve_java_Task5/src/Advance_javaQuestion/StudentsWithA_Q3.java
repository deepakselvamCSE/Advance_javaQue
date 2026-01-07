package Advance_javaQuestion;

//public class StudentsWithA_Q3 {
//
//}
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StudentsWithA_Q3 {
    public static void main(String[] args) {

        // List of student names
        List<String> students = Arrays.asList(
                "Amit", "Rahul", "Anjali", "Suresh", "Akash",
                "Neha", "Arjun", "Vikas", "Asha", "Rohit"
        );

        // Filter students whose names start with 'A'
        List<String> specialStudents = students.stream()
                                                .filter(name -> name.startsWith("A"))
                                                .collect(Collectors.toList());

        System.out.println("Students eligible for special gifts: " + specialStudents);
    }
}

