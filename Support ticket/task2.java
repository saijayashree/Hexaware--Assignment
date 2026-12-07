
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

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
        return ticketNumber + " | " + user + " | "
                + summary + " | Priority: " + priority
                + " | " + creationTime;
    }
}

public class task2 {
    public static void main(String[] args) {

        List<Ticket> tickets = new ArrayList<>();

        tickets.add(new Ticket(104, "Arun", "Login issue", 2,
                LocalDateTime.parse("2026-12-01T10:00:00")));

        tickets.add(new Ticket(102, "Priya", "Payment failure", 3,
                LocalDateTime.parse("2026-12-01T09:30:00")));

        tickets.add(new Ticket(101, "Ravi", "Network issue", 3,
                LocalDateTime.parse("2026-12-01T09:00:00")));

        tickets.add(new Ticket(103, "Kumar", "Email issue", 2,
                LocalDateTime.parse("2026-12-01T09:00:00")));

        tickets.add(new Ticket(105, "Meena", "Server issue", 3,
                LocalDateTime.parse("2026-12-01T09:00:00")));

        tickets.sort(
            Comparator.comparingInt((Ticket t) -> t.priority)
                .reversed()
                .thenComparing(t -> t.creationTime)
                .thenComparingInt(t -> t.ticketNumber)
        );

        System.out.println("Tickets Sorted by Priority:");

        for (Ticket ticket : tickets) {
            System.out.println(ticket);
        }
    }
}
