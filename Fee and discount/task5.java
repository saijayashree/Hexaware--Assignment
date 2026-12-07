
import java.util.Optional;

class Student {

    String name;
    Optional<String> scholarship;

    Student(String name, Optional<String> scholarship) {
        this.name = name;
        this.scholarship = scholarship;
    }
}

public class task5 {

    // Misuse: Optional as a method parameter
    static void displayScholarship(Optional<String> scholarship) {
        if (scholarship.isPresent()) {
            System.out.println("Scholarship: " + scholarship.get());
        }
    }

    // Correct approach: Use a normal parameter
    static void displayScholarshipCorrect(String scholarship) {
        System.out.println("Scholarship: " +
                Optional.ofNullable(scholarship).orElse("Not Available"));
    }

    public static void main(String[] args) {

        // Misuse: Optional as a field
        Student student = new Student(
                "Priya", Optional.of("Merit Scholarship"));

        System.out.println("Student: " + student.name);

        // Misuse: isPresent() followed by get()
        displayScholarship(student.scholarship);

        // Correct Optional usage
        String scholarship = null;

        System.out.println("\nCorrect Optional Usage:");

        Optional<String> result = Optional.ofNullable(scholarship);

        System.out.println("Scholarship: " +
                result.orElse("Not Available"));

        // Using ifPresent()
        result.ifPresent(value ->
                System.out.println("Available: " + value));

        // Using orElseThrow()
        try {
            String value = result.orElseThrow(
                    () -> new IllegalArgumentException(
                            "Scholarship details not found"));

            System.out.println(value);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // Correct method parameter usage
        displayScholarshipCorrect(null);
    }
}
