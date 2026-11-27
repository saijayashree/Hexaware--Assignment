package Electricity;


import java.util.Scanner;

 class ConsumerCategory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter consumer category: ");
        String category = sc.next().toLowerCase();

        double fixedCharge = switch (category) {
            case "domestic" -> 50.0;
            case "commercial" -> 150.0;
            case "industrial" -> 300.0;
            default -> -1.0;
        };

        if (fixedCharge == -1.0) {
            System.out.println("Invalid category");
        } else {
            System.out.println("Fixed Charge: Rs. " + fixedCharge);
        }

        sc.close();
    }
}



 class MeterReading {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int reading;
        int previousReading = 0;

        do {

            System.out.print("Enter meter reading (0 to stop): ");
            reading = sc.nextInt();

            if (reading == 0) {
                System.out.println("Reading stopped");
            }
            else if (reading >= previousReading) {

                int units = reading - previousReading;

                System.out.println("Units consumed: " + units);

                previousReading = reading;
            }
            else {
                System.out.println("Invalid meter reading");
            }

        } while (reading != 0);

        sc.close();
    }
}
