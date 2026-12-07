package Attendace;
//import java.util.*;

 class Task2 {
    public static void main(String[] args) {

        String learner = "Asha";
        int totalClasses = 30;
        int attended = 27;

        double percent = (attended * 100.0) / totalClasses;

        String report = String.format(
                "%-10s %-15s %-10s",
                learner,
                attended + "/" + totalClasses,
                String.format("%.2f%%", percent)
        );

        System.out.println("Attendance Report");
        System.out.println("------------------------------");
        System.out.println(report);

        System.out.println("\nRepeat:");
        System.out.println("*".repeat(20));

        String course = "  Java Full Stack  ";
        System.out.println("Before Strip: '" + course + "'");
        System.out.println("After Strip : '" + course.strip() + "'");

        String text = "AttendanceReport";
        System.out.println("Substring: " + text.substring(0,10));

        String joined = String.join(" | ", "Asha", "Java", "Present");
        System.out.println("Join: " + joined);
    }
}