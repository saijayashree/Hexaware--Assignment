
package Attendace;
import java.util.*;

class Learner {
    int learnerId;
    String learnerName;

    Learner(int learnerId, String learnerName) {
        this.learnerId = learnerId;
        this.learnerName = learnerName;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Learner)) return false;

        Learner l = (Learner) obj;
        return learnerId == l.learnerId;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(learnerId);
    }
}

class Course {
    int courseId;
    String courseName;

    Course(int courseId, String courseName) {
        this.courseId = courseId;
        this.courseName = courseName;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Course)) return false;

        Course c = (Course) obj;
        return courseId == c.courseId;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(courseId);
    }
}

 class Task1 {
    public static void main(String[] args) {

        HashMap<Learner, Course> map = new HashMap<>();

        Learner l1 = new Learner(101, "Asha");
        Learner l2 = new Learner(102, "Ravi");

        Course c1 = new Course(1, "Java");
        Course c2 = new Course(2, "Python");

        map.put(l1, c1);
        map.put(l2, c2);

        for (Map.Entry<Learner, Course> e : map.entrySet()) {
            System.out.println(
                    e.getKey().learnerName + " -> " +
                    e.getValue().courseName);
        }
    }
}