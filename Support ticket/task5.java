
import java.util.ArrayList;
import java.util.Iterator;

class Ticket {
    int ticketNumber;
    String user;
    String status;

    Ticket(int ticketNumber, String user, String status) {
        this.ticketNumber = ticketNumber;
        this.user = user;
        this.status = status;
    }

    public String toString() {
        return ticketNumber + " | " + user + " | " + status;
    }
}

public class task5 {
    public static void main(String[] args) {

        ArrayList<Ticket> tickets = new ArrayList<>();

        tickets.add(new Ticket(101, "Arun", "Open"));
        tickets.add(new Ticket(102, "Priya", "Resolved"));
        tickets.add(new Ticket(103, "Ravi", "Open"));
        tickets.add(new Ticket(104, "Kumar", "Resolved"));
        tickets.add(new Ticket(105, "Meena", "Open"));

        System.out.println("Before Removing Resolved Tickets:");

        for (Ticket ticket : tickets) {
            System.out.println(ticket);
        }

        Iterator<Ticket> iterator = tickets.iterator();

        while (iterator.hasNext()) {
            Ticket ticket = iterator.next();

            if (ticket.status.equals("Resolved")) {
                iterator.remove();
            }
        }

        System.out.println("\nAfter Removing Resolved Tickets:");

        for (Ticket ticket : tickets) {
            System.out.println(ticket);
        }
    }
}
