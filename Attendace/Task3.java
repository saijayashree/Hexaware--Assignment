package Attendace;

public class Task3 {
    public static void main(String[] args) {

        String[] records = {
                "L101|Asha|2024-03-01|P",
                "L102|Ravi|2024-03-01|A",
                "WrongRecord"
        };

        for (String line : records) {

            String[] data = line.split("\\|");

            if (data.length != 4) {
                System.out.println("Malformed Line: " + line);
                continue;
            }

            System.out.println("Learner ID : " + data[0]);
            System.out.println("Name       : " + data[1]);
            System.out.println("Date       : " + data[2]);
            System.out.println("Status     : " + data[3]);
            System.out.println("-------------------");
        }
    }
}