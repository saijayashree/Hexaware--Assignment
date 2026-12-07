package Attendace;

record AttendanceRecord(
        String learnerId,
        String learnerName,
        String date,
        String status
) {}

public class Task4 {
    public static void main(String[] args) {

        AttendanceRecord ar =
                new AttendanceRecord(
                        "L101",
                        "Asha",
                        "2024-03-01",
                        "P"
                );

        System.out.println(ar);

        // ar.learnerName = "Ravi"; // Compilation Error
        // Fields cannot be modified
    }
}