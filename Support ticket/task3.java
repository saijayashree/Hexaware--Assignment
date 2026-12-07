
import java.time.LocalDateTime;
import java.util.PriorityQueue;
import java.util.Comparator;

class Ticket {
    int ticketNumber;
    String user;
    String summary;
    int priority;
    LocalDateTime creationTime;

    Ticket(int ticketNumber, String user, String summary,
           int priority, LocalDateTime creationTime) {
        this.ticketNumber = ticketNumber;
        this.user = user;
        this.summary = summary;
        this.priority = priority;
        this.creationTime = creationTime;
    }

    @Override
    public String toString() {
        return ticketNumber + " | " + user
                + " | Priority: " + priority
                + " | " + creationTime;
    }
}

public class task3 {
    public static void main(String[] args) {

        PriorityQueue<Ticket> queue = new PriorityQueue<>(
            Comparator.comparingInt((Ticket t) -> t.priority)
                .reversed()
                .thenComparing(t -> t.creationTime)
                .thenComparingInt(t -> t.ticketNumber)
        );

        queue.add(new Ticket(104, "Arun", "Login issue", 2,
                LocalDateTime.parse("2026-12-01T10:00:00")));

        queue.add(new Ticket(102, "Priya", "Payment failure", 3,
                LocalDateTime.parse("2026-12-01T09:30:00")));

        queue.add(new Ticket(101, "Ravi", "Network issue", 3,
                LocalDateTime.parse("2026-12-01T09:00:00")));

        queue.add(new Ticket(103, "Kumar", "Email issue", 2,
                LocalDateTime.parse("2026-12-01T09:00:00")));

        queue.add(new Ticket(105, "Meena", "Server issue", 3,
                LocalDateTime.parse("2026-12-01T09:00:00")));

        System.out.println("Serving Support Tickets:");

        while (!queue.isEmpty()) {
            Ticket ticket = queue.poll();
            System.out.println(ticket);
        }
    }
}
