
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Map;

class Ticket {
    int ticketNumber;
    String user;
    String category;

    Ticket(int ticketNumber, String user, String category) {
        this.ticketNumber = ticketNumber;
        this.user = user;
        this.category = category;
    }
}

public class task4 {
    public static void main(String[] args) {

        Ticket[] tickets = {
            new Ticket(101, "Arun", "Network"),
            new Ticket(102, "Priya", "Payment"),
            new Ticket(103, "Arun", "Software"),
            new Ticket(104, "Ravi", "Network"),
            new Ticket(105, "Priya", "Network"),
            new Ticket(106, "Kumar", "Payment")
        };

        // HashMap: Tickets per category
        HashMap<String, Integer> categoryMap = new HashMap<>();

        // TreeMap: Tickets per user
        TreeMap<String, Integer> userMap = new TreeMap<>();

        for (Ticket ticket : tickets) {

            categoryMap.put(
                ticket.category,
                categoryMap.getOrDefault(ticket.category, 0) + 1
            );

            userMap.put(
                ticket.user,
                userMap.getOrDefault(ticket.user, 0) + 1
            );
        }

        System.out.println("Tickets Per Category (HashMap):");

        for (Map.Entry<String, Integer> entry : categoryMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("\nTickets Per User (TreeMap):");

        for (Map.Entry<String, Integer> entry : userMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
