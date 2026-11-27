package Electricity;


import java.util.Scanner;

 class UtilityBillingCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter electricity units: ");
        int units = sc.nextInt();

        double bill = 0;

        if (units >= 0 && units <= 100) {
            bill = units * 1.50;
        }
        else if (units <= 200) {
            bill = (100 * 1.50) + (units - 100) * 2.50;
        }
        else if (units <= 400) {
            bill = (100 * 1.50) + (100 * 2.50)
                    + (units - 200) * 4.00;
        }
        else if (units > 400) {
            bill = (100 * 1.50) + (100 * 2.50)
                    + (200 * 4.00) + (units - 400) * 6.00;
        }
        else {
            System.out.println("Invalid units");
            
        }

        System.out.println("Electricity Bill: Rs. " + bill);

        sc.close();
    }
}

