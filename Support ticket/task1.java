
import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Objects;

class Ticket {
    int ticketNumber;
    String user;
    String summary;
    LocalDateTime creationTime;

    Ticket(int ticketNumber, String user, String summary,
           LocalDateTime creationTime) {
        this.ticketNumber = ticketNumber;
        this.user = user;
        this.summary = summary;
        this.creationTime = creationTime;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (!(obj instanceof Ticket))
            return false;

        Ticket other = (Ticket) obj;

        return user.equalsIgnoreCase(other.user)
                && summary.equalsIgnoreCase(other.summary);
    }

    @Override
    public int hashCode() {
        return Objects.hash(user.toLowerCase(),
                            summary.toLowerCase());
    }

    @Override
    public String toString() {
        return ticketNumber + " | " + user + " | "
                + summary + " | " + creationTime;
    }
}

public class task1 {
    public static void main(String[] args) {

        LinkedHashSet<Ticket> tickets = new LinkedHashSet<>();

        tickets.add(new Ticket(101, "Arun", "Login issue",
                LocalDateTime.parse("2026-12-01T09:00:00")));

        tickets.add(new Ticket(102, "Priya", "Payment failure",
                LocalDateTime.parse("2026-12-01T09:15:00")));

        tickets.add(new Ticket(103, "Arun", "Login issue",
                LocalDateTime.parse("2026-12-01T10:00:00")));

        tickets.add(new Ticket(104, "Ravi", "Network issue",
                LocalDateTime.parse("2026-12-01T10:30:00")));

        System.out.println("Tickets after removing duplicates:");

        for (Ticket ticket : tickets) {
            System.out.println(ticket);
        }

        System.out.println("\nTotal tickets received: 4");
        System.out.println("Duplicate tickets removed: "
                + (4 - tickets.size()));
    }
}
