package Electricity;


import java.util.Scanner;

 class MonthlyStatement {

    static double calculateBill(int units) {

        double bill;

        if (units < 0) {
            return -1;
        }
        else if (units <= 100) {
            bill = units * 1.50;
        }
        else if (units <= 200) {
            bill = 100 * 1.50 + (units - 100) * 2.50;
        }
        else if (units <= 400) {
            bill = 100 * 1.50 + 100 * 2.50
                    + (units - 200) * 4.00;
        }
        else {
            bill = 100 * 1.50 + 100 * 2.50
                    + 200 * 4.00 + (units - 400) * 6.00;
        }

        return bill + 50;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("12-Month Electricity Statement");

        for (int month = 1; month <= 12; month++) {

            System.out.print("Enter units for month " + month + ": ");
            int units = sc.nextInt();

            double bill = calculateBill(units);

            if (bill < 0) {
                System.out.println("Invalid units");
            } else {
                System.out.println("Month " + month +
                        " Bill: Rs. " + bill);
            }
        }

        sc.close();
    }
}
